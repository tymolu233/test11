package org.apache.shiro.config;

import java.beans.PropertyDescriptor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.commons.beanutils.BeanUtilsBean;
import org.apache.commons.beanutils.ConvertUtilsBean;
import org.apache.commons.beanutils.FluentPropertyBeanIntrospector;
import org.apache.commons.beanutils.SuppressPropertiesBeanIntrospector;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.apache.shiro.ShiroException;
import org.apache.shiro.codec.Base64;
import org.apache.shiro.codec.Hex;
import org.apache.shiro.config.event.BeanEvent;
import org.apache.shiro.config.event.ConfiguredBeanEvent;
import org.apache.shiro.config.event.DestroyedBeanEvent;
import org.apache.shiro.config.event.InitializedBeanEvent;
import org.apache.shiro.config.event.InstantiatedBeanEvent;
import org.apache.shiro.event.EventBus;
import org.apache.shiro.event.EventBusAware;
import org.apache.shiro.event.Subscribe;
import org.apache.shiro.event.support.DefaultEventBus;
import org.apache.shiro.util.Assert;
import org.apache.shiro.util.ByteSource;
import org.apache.shiro.util.ClassUtils;
import org.apache.shiro.util.Factory;
import org.apache.shiro.util.LifecycleUtils;
import org.apache.shiro.util.Nameable;
import org.apache.shiro.util.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/config/ReflectionBuilder.class */
public class ReflectionBuilder {
    private static final Logger log = LoggerFactory.getLogger((Class<?>) ReflectionBuilder.class);
    private static final String OBJECT_REFERENCE_BEGIN_TOKEN = "$";
    private static final String ESCAPED_OBJECT_REFERENCE_BEGIN_TOKEN = "\\$";
    private static final String GLOBAL_PROPERTY_PREFIX = "shiro";
    private static final char MAP_KEY_VALUE_DELIMITER = ':';
    private static final String HEX_BEGIN_TOKEN = "0x";
    private static final String NULL_VALUE_TOKEN = "null";
    private static final String EMPTY_STRING_VALUE_TOKEN = "\"\"";
    private static final char STRING_VALUE_DELIMETER = '\"';
    private static final char MAP_PROPERTY_BEGIN_TOKEN = '[';
    private static final char MAP_PROPERTY_END_TOKEN = ']';
    private static final String EVENT_BUS_NAME = "eventBus";
    private final Map<String, Object> objects;
    private Interpolator interpolator;
    private EventBus eventBus;
    private final Map<String, Object> registeredEventSubscribers;
    private final BeanUtilsBean beanUtilsBean;

    private Map<String, Object> createDefaultObjectMap() {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put(EVENT_BUS_NAME, new DefaultEventBus());
        return map;
    }

    public ReflectionBuilder() {
        this(null);
    }

    public ReflectionBuilder(Map<String, ?> defaults) {
        this.beanUtilsBean = new BeanUtilsBean(new ConvertUtilsBean() { // from class: org.apache.shiro.config.ReflectionBuilder.1
            C03451() {
            }

            @Override // org.apache.commons.beanutils.ConvertUtilsBean
            public Object convert(String value, Class clazz) {
                if (clazz.isEnum()) {
                    return Enum.valueOf(clazz, value);
                }
                return super.convert(value, (Class<?>) clazz);
            }
        });
        this.beanUtilsBean.getPropertyUtils().addBeanIntrospector(SuppressPropertiesBeanIntrospector.SUPPRESS_CLASS);
        this.beanUtilsBean.getPropertyUtils().addBeanIntrospector(new FluentPropertyBeanIntrospector());
        this.interpolator = createInterpolator();
        this.objects = createDefaultObjectMap();
        this.registeredEventSubscribers = new LinkedHashMap();
        apply(defaults);
    }

    /* renamed from: org.apache.shiro.config.ReflectionBuilder$1 */
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/config/ReflectionBuilder$1.class */
    class C03451 extends ConvertUtilsBean {
        C03451() {
        }

        @Override // org.apache.commons.beanutils.ConvertUtilsBean
        public Object convert(String value, Class clazz) {
            if (clazz.isEnum()) {
                return Enum.valueOf(clazz, value);
            }
            return super.convert(value, (Class<?>) clazz);
        }
    }

    private void apply(Map<String, ?> objects) {
        if (!isEmpty(objects)) {
            this.objects.putAll(objects);
        }
        EventBus found = findEventBus(this.objects);
        Assert.notNull(found, "An " + EventBus.class.getName() + " instance must be present in the object defaults");
        enableEvents(found);
    }

    public Map<String, ?> getObjects() {
        return this.objects;
    }

    public void setObjects(Map<String, ?> objects) {
        this.objects.clear();
        this.objects.putAll(createDefaultObjectMap());
        apply(objects);
    }

    public void enableEvents(EventBus eventBus) {
        Assert.notNull(eventBus, "EventBus argument cannot be null.");
        for (Object subscriber : this.registeredEventSubscribers.values()) {
            this.eventBus.unregister(subscriber);
        }
        this.registeredEventSubscribers.clear();
        this.eventBus = eventBus;
        for (Map.Entry<String, Object> entry : this.objects.entrySet()) {
            enableEventsIfNecessary(entry.getValue(), entry.getKey());
        }
    }

    public void enableEventsIfNecessary(Object bean, String name) {
        boolean applied = applyEventBusIfNecessary(bean);
        if (!applied && isEventSubscriber(bean, name)) {
            this.eventBus.register(bean);
            this.registeredEventSubscribers.put(name, bean);
        }
    }

    private boolean isEventSubscriber(Object bean, String name) throws SecurityException {
        List annotatedMethods = ClassUtils.getAnnotatedMethods(bean.getClass(), Subscribe.class);
        return !isEmpty(annotatedMethods);
    }

    protected EventBus findEventBus(Map<String, ?> objects) {
        if (isEmpty(objects)) {
            return null;
        }
        Object value = objects.get(EVENT_BUS_NAME);
        if (value != null && (value instanceof EventBus)) {
            return (EventBus) value;
        }
        for (Object v : objects.values()) {
            if (v instanceof EventBus) {
                return (EventBus) v;
            }
        }
        return null;
    }

    private boolean applyEventBusIfNecessary(Object value) {
        if (value instanceof EventBusAware) {
            ((EventBusAware) value).setEventBus(this.eventBus);
            return true;
        }
        return false;
    }

    public Object getBean(String id) {
        return this.objects.get(id);
    }

    public <T> T getBean(String str, Class<T> cls) {
        if (cls == null) {
            throw new NullPointerException("requiredType argument cannot be null.");
        }
        T t = (T) getBean(str);
        if (t == null) {
            return null;
        }
        Assert.state(cls.isAssignableFrom(t.getClass()), "Bean with id [" + str + "] is not of the required type [" + cls.getName() + "].");
        return t;
    }

    private String parseBeanId(String lhs) {
        Assert.notNull(lhs);
        if (lhs.indexOf(46) < 0) {
            return lhs;
        }
        int index = lhs.indexOf(org.springframework.util.ClassUtils.CLASS_FILE_SUFFIX);
        if (index >= 0) {
            return lhs.substring(0, index);
        }
        return null;
    }

    public Map<String, ?> buildObjects(Map<String, String> kvPairs) throws ShiroException {
        if (kvPairs != null && !kvPairs.isEmpty()) {
            BeanConfigurationProcessor processor = new BeanConfigurationProcessor();
            for (Map.Entry<String, String> entry : kvPairs.entrySet()) {
                String lhs = entry.getKey();
                String rhs = this.interpolator.interpolate(entry.getValue());
                String beanId = parseBeanId(lhs);
                if (beanId != null) {
                    processor.add(new InstantiationStatement(beanId, rhs));
                } else {
                    processor.add(new AssignmentStatement(lhs, rhs));
                }
            }
            processor.execute();
        }
        LifecycleUtils.init((Collection) this.objects.values());
        return this.objects;
    }

    public void destroy() {
        Map<String, Object> immutableObjects = Collections.unmodifiableMap(this.objects);
        List<Map.Entry<String, ?>> entries = new ArrayList<>(this.objects.entrySet());
        Collections.reverse(entries);
        for (Map.Entry<String, ?> entry : entries) {
            String id = entry.getKey();
            Object bean = entry.getValue();
            if (bean != this.eventBus) {
                LifecycleUtils.destroy(bean);
                BeanEvent event = new DestroyedBeanEvent(id, bean, immutableObjects);
                this.eventBus.publish(event);
                this.eventBus.unregister(bean);
            }
        }
        LifecycleUtils.destroy(this.eventBus);
    }

    protected void createNewInstance(Map<String, Object> objects, String name, String value) {
        Object currentInstance = objects.get(name);
        if (currentInstance != null) {
            log.info("An instance with name '{}' already exists.  Redefining this object as a new instance of type {}", name, value);
        }
        try {
            Object instance = ClassUtils.newInstance(value);
            if (instance instanceof Nameable) {
                ((Nameable) instance).setName(name);
            }
            objects.put(name, instance);
        } catch (Exception e) {
            String msg = "Unable to instantiate class [" + value + "] for object named '" + name + "'.  Please ensure you've specified the fully qualified class name correctly.";
            throw new ConfigurationException(msg, e);
        }
    }

    protected void applyProperty(String key, String value, Map objects) {
        int index = key.indexOf(46);
        if (index >= 0) {
            String name = key.substring(0, index);
            String property = key.substring(index + 1, key.length());
            if (GLOBAL_PROPERTY_PREFIX.equalsIgnoreCase(name)) {
                applyGlobalProperty(objects, property, value);
                return;
            } else {
                applySingleProperty(objects, name, property, value);
                return;
            }
        }
        throw new IllegalArgumentException("All property keys must contain a '.' character. (e.g. myBean.property = value)  These should already be separated out by buildObjects().");
    }

    protected void applyGlobalProperty(Map objects, String property, String value) {
        for (Object instance : objects.values()) {
            try {
                PropertyDescriptor pd = this.beanUtilsBean.getPropertyUtils().getPropertyDescriptor(instance, property);
                if (pd != null) {
                    applyProperty(instance, property, value);
                }
            } catch (Exception e) {
                String msg = "Error retrieving property descriptor for instance of type [" + instance.getClass().getName() + "] while setting property [" + property + "]";
                throw new ConfigurationException(msg, e);
            }
        }
    }

    protected void applySingleProperty(Map objects, String name, String property, String value) {
        Object instance = objects.get(name);
        if (property.equals("class")) {
            throw new IllegalArgumentException("Property keys should not contain 'class' properties since these should already be separated out by buildObjects().");
        }
        if (instance == null) {
            String msg = "Configuration error.  Specified object [" + name + "] with property [" + property + "] without first defining that object's class.  Please first specify the class property first, e.g. myObject = fully_qualified_class_name and then define additional properties.";
            throw new IllegalArgumentException(msg);
        }
        applyProperty(instance, property, value);
    }

    protected boolean isReference(String value) {
        return value != null && value.startsWith("$");
    }

    protected String getId(String referenceToken) {
        return referenceToken.substring("$".length());
    }

    protected Object getReferencedObject(String id) {
        Object o = (this.objects == null || this.objects.isEmpty()) ? null : this.objects.get(id);
        if (o == null) {
            String msg = "The object with id [" + id + "] has not yet been defined and therefore cannot be referenced.  Please ensure objects are defined in the order in which they should be created and made available for future reference.";
            throw new UnresolveableReferenceException(msg);
        }
        return o;
    }

    protected String unescapeIfNecessary(String value) {
        if (value != null && value.startsWith(ESCAPED_OBJECT_REFERENCE_BEGIN_TOKEN)) {
            return value.substring(ESCAPED_OBJECT_REFERENCE_BEGIN_TOKEN.length() - 1);
        }
        return value;
    }

    protected Object resolveReference(String reference) {
        String id = getId(reference);
        log.debug("Encountered object reference '{}'.  Looking up object with id '{}'", reference, id);
        Object referencedObject = getReferencedObject(id);
        if (referencedObject instanceof Factory) {
            return ((Factory) referencedObject).getInstance();
        }
        return referencedObject;
    }

    protected boolean isTypedProperty(Object object, String propertyName, Class clazz) {
        if (clazz == null) {
            throw new NullPointerException("type (class) argument cannot be null.");
        }
        try {
            PropertyDescriptor descriptor = this.beanUtilsBean.getPropertyUtils().getPropertyDescriptor(object, propertyName);
            if (descriptor == null) {
                String msg = "Property '" + propertyName + "' does not exist for object of type " + object.getClass().getName() + ".";
                throw new ConfigurationException(msg);
            }
            Class propertyClazz = descriptor.getPropertyType();
            return clazz.isAssignableFrom(propertyClazz);
        } catch (ConfigurationException ce) {
            throw ce;
        } catch (Exception e) {
            String msg2 = "Unable to determine if property [" + propertyName + "] represents a " + clazz.getName();
            throw new ConfigurationException(msg2, e);
        }
    }

    protected Set<?> toSet(String sValue) {
        String[] tokens = StringUtils.split(sValue);
        if (tokens == null || tokens.length <= 0) {
            return null;
        }
        if (tokens.length == 1 && isReference(tokens[0])) {
            Object reference = resolveReference(tokens[0]);
            if (reference instanceof Set) {
                return (Set) reference;
            }
        }
        Set<String> setTokens = new LinkedHashSet<>(Arrays.asList(tokens));
        Set<Object> values = new LinkedHashSet<>(setTokens.size());
        for (String token : setTokens) {
            Object value = resolveValue(token);
            values.add(value);
        }
        return values;
    }

    protected Map<?, ?> toMap(String sValue) {
        String[] tokens = StringUtils.split(sValue, ',', '\"', '\"', true, true);
        if (tokens == null || tokens.length <= 0) {
            return null;
        }
        if (tokens.length == 1 && isReference(tokens[0])) {
            Object reference = resolveReference(tokens[0]);
            if (reference instanceof Map) {
                return (Map) reference;
            }
        }
        Map<String, String> mapTokens = new LinkedHashMap<>(tokens.length);
        for (String token : tokens) {
            String[] kvPair = StringUtils.split(token, ':');
            if (kvPair == null || kvPair.length != 2) {
                String msg = "Map property value [" + sValue + "] contained key-value pair token [" + token + "] that does not properly split to a single key and pair.  This must be the case for all map entries.";
                throw new ConfigurationException(msg);
            }
            mapTokens.put(kvPair[0], kvPair[1]);
        }
        Map<Object, Object> map = new LinkedHashMap<>(mapTokens.size());
        for (Map.Entry<String, String> entry : mapTokens.entrySet()) {
            Object key = resolveValue(entry.getKey());
            Object value = resolveValue(entry.getValue());
            map.put(key, value);
        }
        return map;
    }

    protected Collection<?> toCollection(String sValue) {
        String[] tokens = StringUtils.split(sValue);
        if (tokens == null || tokens.length <= 0) {
            return null;
        }
        if (tokens.length == 1 && isReference(tokens[0])) {
            Object reference = resolveReference(tokens[0]);
            if (reference instanceof Collection) {
                return (Collection) reference;
            }
        }
        List<Object> values = new ArrayList<>(tokens.length);
        for (String token : tokens) {
            Object value = resolveValue(token);
            values.add(value);
        }
        return values;
    }

    protected List<?> toList(String sValue) {
        String[] tokens = StringUtils.split(sValue);
        if (tokens == null || tokens.length <= 0) {
            return null;
        }
        if (tokens.length == 1 && isReference(tokens[0])) {
            Object reference = resolveReference(tokens[0]);
            if (reference instanceof List) {
                return (List) reference;
            }
        }
        List<Object> values = new ArrayList<>(tokens.length);
        for (String token : tokens) {
            Object value = resolveValue(token);
            values.add(value);
        }
        return values;
    }

    protected byte[] toBytes(String sValue) {
        byte[] bytes;
        if (sValue == null) {
            return null;
        }
        if (sValue.startsWith(HEX_BEGIN_TOKEN)) {
            String hex = sValue.substring(HEX_BEGIN_TOKEN.length());
            bytes = Hex.decode(hex);
        } else {
            bytes = Base64.decode(sValue);
        }
        return bytes;
    }

    protected Object resolveValue(String stringValue) {
        Object value;
        if (isReference(stringValue)) {
            value = resolveReference(stringValue);
        } else {
            value = unescapeIfNecessary(stringValue);
        }
        return value;
    }

    protected String checkForNullOrEmptyLiteral(String stringValue) {
        if (stringValue == null) {
            return null;
        }
        if (stringValue.equals("\"null\"")) {
            return "null";
        }
        if (stringValue.equals("\"\"\"\"")) {
            return EMPTY_STRING_VALUE_TOKEN;
        }
        return stringValue;
    }

    protected void applyProperty(Object object, String propertyPath, Object value) {
        Object referencedValue;
        int mapBegin = propertyPath.indexOf(91);
        String mapPropertyPath = null;
        String keyString = null;
        String remaining = null;
        if (mapBegin >= 0) {
            mapPropertyPath = propertyPath.substring(0, mapBegin);
            int mapEnd = propertyPath.indexOf(93, mapBegin);
            keyString = propertyPath.substring(mapBegin + 1, mapEnd);
            if (propertyPath.length() > mapEnd + 1) {
                remaining = propertyPath.substring(mapEnd + 1);
                if (remaining.startsWith(".")) {
                    remaining = StringUtils.clean(remaining.substring(1));
                }
            }
        }
        if (remaining == null) {
            if (keyString == null) {
                setProperty(object, propertyPath, value);
                return;
            }
            if (isTypedProperty(object, mapPropertyPath, Map.class)) {
                Map map = (Map) getProperty(object, mapPropertyPath);
                Object mapKey = resolveValue(keyString);
                map.put(mapKey, value);
                return;
            } else {
                int index = Integer.valueOf(keyString).intValue();
                setIndexedProperty(object, mapPropertyPath, index, value);
                return;
            }
        }
        if (isTypedProperty(object, mapPropertyPath, Map.class)) {
            Map map2 = (Map) getProperty(object, mapPropertyPath);
            Object mapKey2 = resolveValue(keyString);
            referencedValue = map2.get(mapKey2);
        } else {
            int index2 = Integer.valueOf(keyString).intValue();
            referencedValue = getIndexedProperty(object, mapPropertyPath, index2);
        }
        if (referencedValue == null) {
            throw new ConfigurationException("Referenced map/array value '" + mapPropertyPath + "[" + keyString + "]' does not exist.");
        }
        applyProperty(referencedValue, remaining, value);
    }

    private void setProperty(Object object, String propertyPath, Object value) {
        try {
            if (log.isTraceEnabled()) {
                log.trace("Applying property [{}] value [{}] on object of type [{}]", propertyPath, value, object.getClass().getName());
            }
            this.beanUtilsBean.setProperty(object, propertyPath, value);
        } catch (Exception e) {
            String msg = "Unable to set property '" + propertyPath + "' with value [" + value + "] on object of type " + (object != null ? object.getClass().getName() : null) + ".  If '" + value + "' is a reference to another (previously defined) object, prefix it with '$' to indicate that the referenced object should be used as the actual value.  For example, $" + value;
            throw new ConfigurationException(msg, e);
        }
    }

    private Object getProperty(Object object, String propertyPath) {
        try {
            return this.beanUtilsBean.getPropertyUtils().getProperty(object, propertyPath);
        } catch (Exception e) {
            throw new ConfigurationException("Unable to access property '" + propertyPath + OperatorName.SHOW_TEXT_LINE, e);
        }
    }

    private void setIndexedProperty(Object object, String propertyPath, int index, Object value) {
        try {
            this.beanUtilsBean.getPropertyUtils().setIndexedProperty(object, propertyPath, index, value);
        } catch (Exception e) {
            throw new ConfigurationException("Unable to set array property '" + propertyPath + OperatorName.SHOW_TEXT_LINE, e);
        }
    }

    private Object getIndexedProperty(Object object, String propertyPath, int index) {
        try {
            return this.beanUtilsBean.getPropertyUtils().getIndexedProperty(object, propertyPath, index);
        } catch (Exception e) {
            throw new ConfigurationException("Unable to acquire array property '" + propertyPath + OperatorName.SHOW_TEXT_LINE, e);
        }
    }

    protected boolean isIndexedPropertyAssignment(String propertyPath) {
        return propertyPath.endsWith("]");
    }

    protected void applyProperty(Object object, String propertyName, String stringValue) {
        Object value;
        if ("null".equals(stringValue)) {
            value = null;
        } else if (EMPTY_STRING_VALUE_TOKEN.equals(stringValue)) {
            value = "";
        } else if (isIndexedPropertyAssignment(propertyName)) {
            String checked = checkForNullOrEmptyLiteral(stringValue);
            value = resolveValue(checked);
        } else if (isTypedProperty(object, propertyName, Set.class)) {
            value = toSet(stringValue);
        } else if (isTypedProperty(object, propertyName, Map.class)) {
            value = toMap(stringValue);
        } else if (isTypedProperty(object, propertyName, List.class)) {
            value = toList(stringValue);
        } else if (isTypedProperty(object, propertyName, Collection.class)) {
            value = toCollection(stringValue);
        } else if (isTypedProperty(object, propertyName, byte[].class)) {
            value = toBytes(stringValue);
        } else if (isTypedProperty(object, propertyName, ByteSource.class)) {
            byte[] bytes = toBytes(stringValue);
            value = ByteSource.Util.bytes(bytes);
        } else {
            String checked2 = checkForNullOrEmptyLiteral(stringValue);
            value = resolveValue(checked2);
        }
        applyProperty(object, propertyName, value);
    }

    private Interpolator createInterpolator() {
        if (ClassUtils.isAvailable("org.apache.commons.configuration2.interpol.ConfigurationInterpolator")) {
            return new CommonsInterpolator();
        }
        return new DefaultInterpolator();
    }

    public void setInterpolator(Interpolator interpolator) {
        this.interpolator = interpolator;
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/config/ReflectionBuilder$BeanConfigurationProcessor.class */
    private class BeanConfigurationProcessor {
        private final List<Statement> statements;
        private final List<BeanConfiguration> beanConfigurations;

        private BeanConfigurationProcessor() {
            this.statements = new ArrayList();
            this.beanConfigurations = new ArrayList();
        }

        /* synthetic */ BeanConfigurationProcessor(ReflectionBuilder x0, C03451 x1) {
            this();
        }

        public void add(Statement statement) {
            this.statements.add(statement);
            if (statement instanceof InstantiationStatement) {
                InstantiationStatement is = (InstantiationStatement) statement;
                this.beanConfigurations.add(new BeanConfiguration(is));
                return;
            }
            AssignmentStatement as = (AssignmentStatement) statement;
            boolean addedToConfig = false;
            String beanName = as.getRootBeanName();
            int i = this.beanConfigurations.size() - 1;
            while (true) {
                if (i < 0) {
                    break;
                }
                BeanConfiguration mostRecent = this.beanConfigurations.get(i);
                String mostRecentBeanName = mostRecent.getBeanName();
                if (!beanName.equals(mostRecentBeanName)) {
                    i--;
                } else {
                    mostRecent.add(as);
                    addedToConfig = true;
                    break;
                }
            }
            if (!addedToConfig) {
                this.beanConfigurations.add(new BeanConfiguration(as));
            }
        }

        public void execute() throws ShiroException {
            for (Statement statement : this.statements) {
                statement.execute();
                BeanConfiguration bd = statement.getBeanConfiguration();
                if (bd.isExecuted()) {
                    if (bd.getBeanName().equals(ReflectionBuilder.EVENT_BUS_NAME)) {
                        EventBus eventBus = (EventBus) bd.getBean();
                        ReflectionBuilder.this.enableEvents(eventBus);
                    }
                    if (!bd.isGlobalConfig()) {
                        BeanEvent event = new ConfiguredBeanEvent(bd.getBeanName(), bd.getBean(), Collections.unmodifiableMap(ReflectionBuilder.this.objects));
                        ReflectionBuilder.this.eventBus.publish(event);
                    }
                    LifecycleUtils.init(bd.getBean());
                    if (!bd.isGlobalConfig()) {
                        BeanEvent event2 = new InitializedBeanEvent(bd.getBeanName(), bd.getBean(), Collections.unmodifiableMap(ReflectionBuilder.this.objects));
                        ReflectionBuilder.this.eventBus.publish(event2);
                    }
                }
            }
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/config/ReflectionBuilder$BeanConfiguration.class */
    private class BeanConfiguration {
        private final InstantiationStatement instantiationStatement;
        private final List<AssignmentStatement> assignments;
        private final String beanName;
        private Object bean;

        /* synthetic */ BeanConfiguration(ReflectionBuilder x0, InstantiationStatement x1, C03451 x2) {
            this(x1);
        }

        /* synthetic */ BeanConfiguration(ReflectionBuilder x0, AssignmentStatement x1, C03451 x2) {
            this(x1);
        }

        private BeanConfiguration(InstantiationStatement statement) {
            this.assignments = new ArrayList();
            statement.setBeanConfiguration(this);
            this.instantiationStatement = statement;
            this.beanName = statement.lhs;
        }

        private BeanConfiguration(AssignmentStatement as) {
            this.assignments = new ArrayList();
            this.instantiationStatement = null;
            this.beanName = as.getRootBeanName();
            add(as);
        }

        public String getBeanName() {
            return this.beanName;
        }

        public boolean isGlobalConfig() {
            return ReflectionBuilder.GLOBAL_PROPERTY_PREFIX.equals(getBeanName());
        }

        public void add(AssignmentStatement as) {
            as.setBeanConfiguration(this);
            this.assignments.add(as);
        }

        public void setBean(Object bean) {
            this.bean = bean;
        }

        public Object getBean() {
            return this.bean;
        }

        public boolean isExecuted() {
            if (this.instantiationStatement != null && !this.instantiationStatement.isExecuted()) {
                return false;
            }
            for (AssignmentStatement as : this.assignments) {
                if (!as.isExecuted()) {
                    return false;
                }
            }
            return true;
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/config/ReflectionBuilder$Statement.class */
    private abstract class Statement {
        protected final String lhs;
        protected final String rhs;
        protected Object bean;
        private Object result;
        private boolean executed;
        private BeanConfiguration beanConfiguration;

        protected abstract Object doExecute();

        /* synthetic */ Statement(ReflectionBuilder x0, String x1, String x2, C03451 x3) {
            this(x1, x2);
        }

        private Statement(String lhs, String rhs) {
            this.lhs = lhs;
            this.rhs = rhs;
            this.executed = false;
        }

        public void setBeanConfiguration(BeanConfiguration bd) {
            this.beanConfiguration = bd;
        }

        public BeanConfiguration getBeanConfiguration() {
            return this.beanConfiguration;
        }

        public Object execute() {
            if (!isExecuted()) {
                this.result = doExecute();
                this.executed = true;
            }
            if (!getBeanConfiguration().isGlobalConfig()) {
                Assert.notNull(this.bean, "Implementation must set the root bean for which it executed.");
            }
            return this.result;
        }

        public Object getBean() {
            return this.bean;
        }

        protected void setBean(Object bean) {
            this.bean = bean;
            if (this.beanConfiguration.getBean() == null) {
                this.beanConfiguration.setBean(bean);
            }
        }

        public Object getResult() {
            return this.result;
        }

        public boolean isExecuted() {
            return this.executed;
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/config/ReflectionBuilder$InstantiationStatement.class */
    private class InstantiationStatement extends Statement {
        /* synthetic */ InstantiationStatement(ReflectionBuilder x0, String x1, String x2, C03451 x3) {
            this(x1, x2);
        }

        private InstantiationStatement(String lhs, String rhs) {
            super(lhs, rhs);
        }

        @Override // org.apache.shiro.config.ReflectionBuilder.Statement
        protected Object doExecute() {
            String beanName = this.lhs;
            ReflectionBuilder.this.createNewInstance(ReflectionBuilder.this.objects, beanName, this.rhs);
            Object instantiated = ReflectionBuilder.this.objects.get(beanName);
            setBean(instantiated);
            ReflectionBuilder.this.enableEventsIfNecessary(instantiated, beanName);
            BeanEvent event = new InstantiatedBeanEvent(beanName, instantiated, Collections.unmodifiableMap(ReflectionBuilder.this.objects));
            ReflectionBuilder.this.eventBus.publish(event);
            return instantiated;
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/config/ReflectionBuilder$AssignmentStatement.class */
    private class AssignmentStatement extends Statement {
        private final String rootBeanName;

        /* synthetic */ AssignmentStatement(ReflectionBuilder x0, String x1, String x2, C03451 x3) {
            this(x1, x2);
        }

        private AssignmentStatement(String lhs, String rhs) {
            super(lhs, rhs);
            int index = lhs.indexOf(46);
            this.rootBeanName = lhs.substring(0, index);
        }

        @Override // org.apache.shiro.config.ReflectionBuilder.Statement
        protected Object doExecute() {
            ReflectionBuilder.this.applyProperty(this.lhs, this.rhs, ReflectionBuilder.this.objects);
            Object bean = ReflectionBuilder.this.objects.get(this.rootBeanName);
            setBean(bean);
            return null;
        }

        public String getRootBeanName() {
            return this.rootBeanName;
        }
    }

    private static boolean isEmpty(Map m) {
        return m == null || m.isEmpty();
    }

    private static boolean isEmpty(Collection c) {
        return c == null || c.isEmpty();
    }
}
