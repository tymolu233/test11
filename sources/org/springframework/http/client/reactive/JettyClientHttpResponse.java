package org.springframework.http.client.reactive;

import java.lang.reflect.Method;
import java.net.HttpCookie;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.eclipse.jetty.client.api.Response;
import org.eclipse.jetty.reactive.client.ReactiveResponse;
import org.reactivestreams.Publisher;
import org.springframework.core.p008io.buffer.DataBuffer;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.lang.Nullable;
import org.springframework.util.Assert;
import org.springframework.util.CollectionUtils;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.util.ReflectionUtils;
import reactor.core.publisher.Flux;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-web-5.3.23.jar:org/springframework/http/client/reactive/JettyClientHttpResponse.class */
class JettyClientHttpResponse implements ClientHttpResponse {
    private static final Pattern SAMESITE_PATTERN = Pattern.compile("(?i).*SameSite=(Strict|Lax|None).*");
    private static final ClassLoader classLoader = JettyClientHttpResponse.class.getClassLoader();
    private static final boolean jetty10Present;
    private final ReactiveResponse reactiveResponse;
    private final Flux<DataBuffer> content;
    private final HttpHeaders headers;

    static {
        try {
            Class<?> httpFieldsClass = classLoader.loadClass("org.eclipse.jetty.http.HttpFields");
            jetty10Present = httpFieldsClass.isInterface();
        } catch (ClassNotFoundException ex) {
            throw new IllegalStateException("No compatible Jetty version found", ex);
        }
    }

    public JettyClientHttpResponse(ReactiveResponse reactiveResponse, Publisher<DataBuffer> content) {
        MultiValueMap<String, String> jettyHeadersAdapter;
        this.reactiveResponse = reactiveResponse;
        this.content = Flux.from(content);
        if (jetty10Present) {
            jettyHeadersAdapter = Jetty10HttpFieldsHelper.getHttpHeaders(reactiveResponse);
        } else {
            jettyHeadersAdapter = new JettyHeadersAdapter(reactiveResponse.getHeaders());
        }
        MultiValueMap<String, String> headers = jettyHeadersAdapter;
        this.headers = HttpHeaders.readOnlyHttpHeaders(headers);
    }

    @Override // org.springframework.http.client.reactive.ClientHttpResponse
    public HttpStatus getStatusCode() {
        return HttpStatus.valueOf(getRawStatusCode());
    }

    @Override // org.springframework.http.client.reactive.ClientHttpResponse
    public int getRawStatusCode() {
        return this.reactiveResponse.getStatus();
    }

    @Override // org.springframework.http.client.reactive.ClientHttpResponse
    public MultiValueMap<String, ResponseCookie> getCookies() {
        MultiValueMap<String, ResponseCookie> result = new LinkedMultiValueMap<>();
        List<String> cookieHeader = getHeaders().get(HttpHeaders.SET_COOKIE);
        if (cookieHeader != null) {
            cookieHeader.forEach(header -> {
                HttpCookie.parse(header).forEach(cookie -> {
                    result.add(cookie.getName(), ResponseCookie.fromClientResponse(cookie.getName(), cookie.getValue()).domain(cookie.getDomain()).path(cookie.getPath()).maxAge(cookie.getMaxAge()).secure(cookie.getSecure()).httpOnly(cookie.isHttpOnly()).sameSite(parseSameSite(header)).build());
                });
            });
        }
        return CollectionUtils.unmodifiableMultiValueMap(result);
    }

    @Nullable
    private static String parseSameSite(String headerValue) {
        Matcher matcher = SAMESITE_PATTERN.matcher(headerValue);
        if (matcher.matches()) {
            return matcher.group(1);
        }
        return null;
    }

    @Override // org.springframework.http.ReactiveHttpInputMessage
    public Flux<DataBuffer> getBody() {
        return this.content;
    }

    @Override // org.springframework.http.HttpMessage
    public HttpHeaders getHeaders() {
        return this.headers;
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-web-5.3.23.jar:org/springframework/http/client/reactive/JettyClientHttpResponse$Jetty10HttpFieldsHelper.class */
    private static class Jetty10HttpFieldsHelper {
        private static final Method getHeadersMethod;
        private static final Method getNameMethod;
        private static final Method getValueMethod;

        private Jetty10HttpFieldsHelper() {
        }

        static {
            try {
                getHeadersMethod = Response.class.getMethod("getHeaders", new Class[0]);
                Class<?> type = JettyClientHttpResponse.classLoader.loadClass("org.eclipse.jetty.http.HttpField");
                getNameMethod = type.getMethod("getName", new Class[0]);
                getValueMethod = type.getMethod("getValue", new Class[0]);
            } catch (ClassNotFoundException | NoSuchMethodException ex) {
                throw new IllegalStateException("No compatible Jetty version found", ex);
            }
        }

        public static HttpHeaders getHttpHeaders(ReactiveResponse response) {
            HttpHeaders headers = new HttpHeaders();
            Iterable<?> iterator = (Iterable) ReflectionUtils.invokeMethod(getHeadersMethod, response.getResponse());
            Assert.notNull(iterator, "Iterator must not be null");
            for (Object field : iterator) {
                String name = (String) ReflectionUtils.invokeMethod(getNameMethod, field);
                Assert.notNull(name, "Header name must not be null");
                String value = (String) ReflectionUtils.invokeMethod(getValueMethod, field);
                headers.add(name, value);
            }
            return headers;
        }
    }
}
