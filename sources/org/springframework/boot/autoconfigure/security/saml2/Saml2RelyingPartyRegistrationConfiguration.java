package org.springframework.boot.autoconfigure.security.saml2;

import java.io.IOException;
import java.io.InputStream;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.interfaces.RSAPrivateKey;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.security.saml2.Saml2RelyingPartyProperties;
import org.springframework.boot.context.properties.PropertyMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Conditional;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.p008io.Resource;
import org.springframework.security.converter.RsaKeyConverters;
import org.springframework.security.saml2.core.Saml2X509Credential;
import org.springframework.security.saml2.provider.service.registration.InMemoryRelyingPartyRegistrationRepository;
import org.springframework.security.saml2.provider.service.registration.RelyingPartyRegistration;
import org.springframework.security.saml2.provider.service.registration.RelyingPartyRegistrationRepository;
import org.springframework.security.saml2.provider.service.registration.RelyingPartyRegistrations;
import org.springframework.util.Assert;
import org.springframework.util.StringUtils;

@ConditionalOnMissingBean({RelyingPartyRegistrationRepository.class})
@Configuration(proxyBeanMethods = false)
@Conditional({RegistrationConfiguredCondition.class})
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-boot-autoconfigure-2.6.13.jar:org/springframework/boot/autoconfigure/security/saml2/Saml2RelyingPartyRegistrationConfiguration.class */
class Saml2RelyingPartyRegistrationConfiguration {
    Saml2RelyingPartyRegistrationConfiguration() {
    }

    @Bean
    RelyingPartyRegistrationRepository relyingPartyRegistrationRepository(Saml2RelyingPartyProperties properties) {
        List<RelyingPartyRegistration> registrations = (List) properties.getRegistration().entrySet().stream().map(this::asRegistration).collect(Collectors.toList());
        return new InMemoryRelyingPartyRegistrationRepository(registrations);
    }

    private RelyingPartyRegistration asRegistration(Map.Entry<String, Saml2RelyingPartyProperties.Registration> entry) {
        return asRegistration(entry.getKey(), entry.getValue());
    }

    private RelyingPartyRegistration asRegistration(String id, Saml2RelyingPartyProperties.Registration properties) {
        RelyingPartyRegistration.Builder builderWithRegistrationId;
        boolean usingMetadata = StringUtils.hasText(properties.getIdentityprovider().getMetadataUri());
        if (usingMetadata) {
            builderWithRegistrationId = RelyingPartyRegistrations.fromMetadataLocation(properties.getIdentityprovider().getMetadataUri()).registrationId(id);
        } else {
            builderWithRegistrationId = RelyingPartyRegistration.withRegistrationId(id);
        }
        RelyingPartyRegistration.Builder builder = builderWithRegistrationId;
        builder.assertionConsumerServiceLocation(properties.getAcs().getLocation());
        builder.assertionConsumerServiceBinding(properties.getAcs().getBinding());
        builder.assertingPartyDetails(mapIdentityProvider(properties, usingMetadata));
        builder.signingX509Credentials(credentials -> {
            Stream<R> map = properties.getSigning().getCredentials().stream().map(this::asSigningCredential);
            credentials.getClass();
            map.forEach((v1) -> {
                r1.add(v1);
            });
        });
        builder.decryptionX509Credentials(credentials2 -> {
            Stream<R> map = properties.getDecryption().getCredentials().stream().map(this::asDecryptionCredential);
            credentials2.getClass();
            map.forEach((v1) -> {
                r1.add(v1);
            });
        });
        builder.assertingPartyDetails(details -> {
            details.verificationX509Credentials(credentials3 -> {
                Stream<R> map = properties.getIdentityprovider().getVerification().getCredentials().stream().map(this::asVerificationCredential);
                credentials3.getClass();
                map.forEach((v1) -> {
                    r1.add(v1);
                });
            });
        });
        builder.entityId(properties.getEntityId());
        RelyingPartyRegistration registration = builder.build();
        boolean signRequest = registration.getAssertingPartyDetails().getWantAuthnRequestsSigned();
        validateSigningCredentials(properties, signRequest);
        return registration;
    }

    private Consumer<RelyingPartyRegistration.AssertingPartyDetails.Builder> mapIdentityProvider(Saml2RelyingPartyProperties.Registration properties, boolean usingMetadata) {
        PropertyMapper map = PropertyMapper.get().alwaysApplyingWhenNonNull();
        Saml2RelyingPartyProperties.Identityprovider identityprovider = properties.getIdentityprovider();
        return details -> {
            identityprovider.getClass();
            PropertyMapper.Source sourceFrom = map.from(identityprovider::getEntityId);
            details.getClass();
            sourceFrom.m47to(details::entityId);
            Saml2RelyingPartyProperties.Identityprovider.Singlesignon singlesignon = identityprovider.getSinglesignon();
            singlesignon.getClass();
            PropertyMapper.Source sourceWhenNonNull = map.from(singlesignon::getBinding).whenNonNull();
            details.getClass();
            sourceWhenNonNull.m47to(details::singleSignOnServiceBinding);
            Saml2RelyingPartyProperties.Identityprovider.Singlesignon singlesignon2 = identityprovider.getSinglesignon();
            singlesignon2.getClass();
            PropertyMapper.Source sourceFrom2 = map.from(singlesignon2::getUrl);
            details.getClass();
            sourceFrom2.m47to(details::singleSignOnServiceLocation);
            Saml2RelyingPartyProperties.Identityprovider.Singlesignon singlesignon3 = identityprovider.getSinglesignon();
            singlesignon3.getClass();
            PropertyMapper.Source sourceWhen = map.from(singlesignon3::isSignRequest).when(signRequest -> {
                return !usingMetadata;
            });
            details.getClass();
            sourceWhen.m47to((v1) -> {
                r1.wantAuthnRequestsSigned(v1);
            });
        };
    }

    private void validateSigningCredentials(Saml2RelyingPartyProperties.Registration properties, boolean signRequest) {
        if (signRequest) {
            Assert.state(!properties.getSigning().getCredentials().isEmpty(), "Signing credentials must not be empty when authentication requests require signing.");
        }
    }

    private Saml2X509Credential asSigningCredential(Saml2RelyingPartyProperties.Registration.Signing.Credential properties) throws IOException {
        RSAPrivateKey privateKey = readPrivateKey(properties.getPrivateKeyLocation());
        X509Certificate certificate = readCertificate(properties.getCertificateLocation());
        return new Saml2X509Credential(privateKey, certificate, new Saml2X509Credential.Saml2X509CredentialType[]{Saml2X509Credential.Saml2X509CredentialType.SIGNING});
    }

    private Saml2X509Credential asDecryptionCredential(Saml2RelyingPartyProperties.Decryption.Credential properties) throws IOException {
        RSAPrivateKey privateKey = readPrivateKey(properties.getPrivateKeyLocation());
        X509Certificate certificate = readCertificate(properties.getCertificateLocation());
        return new Saml2X509Credential(privateKey, certificate, new Saml2X509Credential.Saml2X509CredentialType[]{Saml2X509Credential.Saml2X509CredentialType.DECRYPTION});
    }

    private Saml2X509Credential asVerificationCredential(Saml2RelyingPartyProperties.Identityprovider.Verification.Credential properties) throws IOException {
        X509Certificate certificate = readCertificate(properties.getCertificateLocation());
        return new Saml2X509Credential(certificate, new Saml2X509Credential.Saml2X509CredentialType[]{Saml2X509Credential.Saml2X509CredentialType.ENCRYPTION, Saml2X509Credential.Saml2X509CredentialType.VERIFICATION});
    }

    private RSAPrivateKey readPrivateKey(Resource location) throws IOException {
        Assert.state(location != null, "No private key location specified");
        Assert.state(location.exists(), (Supplier<String>) () -> {
            return "Private key location '" + location + "' does not exist";
        });
        try {
            InputStream inputStream = location.getInputStream();
            Throwable th = null;
            try {
                try {
                    RSAPrivateKey rSAPrivateKey = (RSAPrivateKey) RsaKeyConverters.pkcs8().convert(inputStream);
                    if (inputStream != null) {
                        if (0 != 0) {
                            try {
                                inputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        } else {
                            inputStream.close();
                        }
                    }
                    return rSAPrivateKey;
                } finally {
                }
            } finally {
            }
        } catch (Exception ex) {
            throw new IllegalArgumentException(ex);
        }
    }

    private X509Certificate readCertificate(Resource location) throws IOException {
        Assert.state(location != null, "No certificate location specified");
        Assert.state(location.exists(), (Supplier<String>) () -> {
            return "Certificate  location '" + location + "' does not exist";
        });
        try {
            InputStream inputStream = location.getInputStream();
            Throwable th = null;
            try {
                try {
                    X509Certificate x509Certificate = (X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(inputStream);
                    if (inputStream != null) {
                        if (0 != 0) {
                            try {
                                inputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        } else {
                            inputStream.close();
                        }
                    }
                    return x509Certificate;
                } finally {
                }
            } finally {
            }
        } catch (Exception ex) {
            throw new IllegalArgumentException(ex);
        }
    }
}
