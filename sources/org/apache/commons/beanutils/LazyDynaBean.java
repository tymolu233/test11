package org.apache.commons.beanutils;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.contentstream.operator.OperatorName;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/commons-beanutils-1.9.4.jar:org/apache/commons/beanutils/LazyDynaBean.class */
public class LazyDynaBean implements DynaBean, Serializable {
    private transient Log logger;
    protected static final BigInteger BigInteger_ZERO = new BigInteger("0");
    protected static final BigDecimal BigDecimal_ZERO = new BigDecimal("0");
    protected static final Character Character_SPACE = new Character(' ');
    protected static final Byte Byte_ZERO = new Byte((byte) 0);
    protected static final Short Short_ZERO = new Short((short) 0);
    protected static final Integer Integer_ZERO = new Integer(0);
    protected static final Long Long_ZERO = new Long(0);
    protected static final Float Float_ZERO = new Float(0.0f);
    protected static final Double Double_ZERO = new Double(0.0d);
    protected Map<String, Object> values;
    private transient Map<String, Object> mapDecorator;
    protected MutableDynaClass dynaClass;

    public LazyDynaBean() {
        this(new LazyDynaClass());
    }

    public LazyDynaBean(String name) {
        this(new LazyDynaClass(name));
    }

    public LazyDynaBean(DynaClass dynaClass) {
        this.logger = LogFactory.getLog((Class<?>) LazyDynaBean.class);
        this.values = newMap();
        if (dynaClass instanceof MutableDynaClass) {
            this.dynaClass = (MutableDynaClass) dynaClass;
        } else {
            this.dynaClass = new LazyDynaClass(dynaClass.getName(), dynaClass.getDynaProperties());
        }
    }

    public Map<String, Object> getMap() {
        if (this.mapDecorator == null) {
            this.mapDecorator = new DynaBeanPropertyMapDecorator(this);
        }
        return this.mapDecorator;
    }

    public int size(String name) {
        if (name == null) {
            throw new IllegalArgumentException("No property name specified");
        }
        Object value = this.values.get(name);
        if (value == null) {
            return 0;
        }
        if (value instanceof Map) {
            return ((Map) value).size();
        }
        if (value instanceof List) {
            return ((List) value).size();
        }
        if (value.getClass().isArray()) {
            return Array.getLength(value);
        }
        return 0;
    }

    @Override // org.apache.commons.beanutils.DynaBean
    public boolean contains(String name, String key) {
        if (name == null) {
            throw new IllegalArgumentException("No property name specified");
        }
        Object value = this.values.get(name);
        if (value != null && (value instanceof Map)) {
            return ((Map) value).containsKey(key);
        }
        return false;
    }

    @Override // org.apache.commons.beanutils.DynaBean
    public Object get(String name) {
        if (name == null) {
            throw new IllegalArgumentException("No property name specified");
        }
        Object value = this.values.get(name);
        if (value != null) {
            return value;
        }
        if (!isDynaProperty(name)) {
            return null;
        }
        Object value2 = createProperty(name, this.dynaClass.getDynaProperty(name).getType());
        if (value2 != null) {
            set(name, value2);
        }
        return value2;
    }

    @Override // org.apache.commons.beanutils.DynaBean
    public Object get(String name, int index) throws ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        if (!isDynaProperty(name)) {
            set(name, defaultIndexedProperty(name));
        }
        Object indexedProperty = get(name);
        if (!this.dynaClass.getDynaProperty(name).isIndexed()) {
            throw new IllegalArgumentException("Non-indexed property for '" + name + "[" + index + "]' " + this.dynaClass.getDynaProperty(name).getName());
        }
        Object indexedProperty2 = growIndexedProperty(name, indexedProperty, index);
        if (indexedProperty2.getClass().isArray()) {
            return Array.get(indexedProperty2, index);
        }
        if (indexedProperty2 instanceof List) {
            return ((List) indexedProperty2).get(index);
        }
        throw new IllegalArgumentException("Non-indexed property for '" + name + "[" + index + "]' " + indexedProperty2.getClass().getName());
    }

    @Override // org.apache.commons.beanutils.DynaBean
    public Object get(String name, String key) {
        if (!isDynaProperty(name)) {
            set(name, defaultMappedProperty(name));
        }
        Object mappedProperty = get(name);
        if (!this.dynaClass.getDynaProperty(name).isMapped()) {
            throw new IllegalArgumentException("Non-mapped property for '" + name + "(" + key + ")' " + this.dynaClass.getDynaProperty(name).getType().getName());
        }
        if (mappedProperty instanceof Map) {
            return ((Map) mappedProperty).get(key);
        }
        throw new IllegalArgumentException("Non-mapped property for '" + name + "(" + key + ")'" + mappedProperty.getClass().getName());
    }

    @Override // org.apache.commons.beanutils.DynaBean
    public DynaClass getDynaClass() {
        return this.dynaClass;
    }

    @Override // org.apache.commons.beanutils.DynaBean
    public void remove(String name, String key) {
        if (name == null) {
            throw new IllegalArgumentException("No property name specified");
        }
        Object value = this.values.get(name);
        if (value == null) {
            return;
        }
        if (value instanceof Map) {
            ((Map) value).remove(key);
            return;
        }
        throw new IllegalArgumentException("Non-mapped property for '" + name + "(" + key + ")'" + value.getClass().getName());
    }

    @Override // org.apache.commons.beanutils.DynaBean
    public void set(String name, Object value) {
        if (!isDynaProperty(name)) {
            if (this.dynaClass.isRestricted()) {
                throw new IllegalArgumentException("Invalid property name '" + name + "' (DynaClass is restricted)");
            }
            if (value == null) {
                this.dynaClass.add(name);
            } else {
                this.dynaClass.add(name, value.getClass());
            }
        }
        DynaProperty descriptor = this.dynaClass.getDynaProperty(name);
        if (value == null) {
            if (descriptor.getType().isPrimitive()) {
                throw new NullPointerException("Primitive value for '" + name + OperatorName.SHOW_TEXT_LINE);
            }
        } else if (!isAssignable(descriptor.getType(), value.getClass())) {
            throw new ConversionException("Cannot assign value of type '" + value.getClass().getName() + "' to property '" + name + "' of type '" + descriptor.getType().getName() + OperatorName.SHOW_TEXT_LINE);
        }
        this.values.put(name, value);
    }

    @Override // org.apache.commons.beanutils.DynaBean
    public void set(String name, int index, Object value) throws ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        if (!isDynaProperty(name)) {
            set(name, defaultIndexedProperty(name));
        }
        Object indexedProperty = get(name);
        if (!this.dynaClass.getDynaProperty(name).isIndexed()) {
            throw new IllegalArgumentException("Non-indexed property for '" + name + "[" + index + "]'" + this.dynaClass.getDynaProperty(name).getType().getName());
        }
        Object indexedProperty2 = growIndexedProperty(name, indexedProperty, index);
        if (indexedProperty2.getClass().isArray()) {
            Array.set(indexedProperty2, index, value);
        } else {
            if (indexedProperty2 instanceof List) {
                List<Object> values = (List) indexedProperty2;
                values.set(index, value);
                return;
            }
            throw new IllegalArgumentException("Non-indexed property for '" + name + "[" + index + "]' " + indexedProperty2.getClass().getName());
        }
    }

    @Override // org.apache.commons.beanutils.DynaBean
    public void set(String name, String key, Object value) {
        if (!isDynaProperty(name)) {
            set(name, defaultMappedProperty(name));
        }
        Object mappedProperty = get(name);
        if (!this.dynaClass.getDynaProperty(name).isMapped()) {
            throw new IllegalArgumentException("Non-mapped property for '" + name + "(" + key + ")'" + this.dynaClass.getDynaProperty(name).getType().getName());
        }
        Map<String, Object> valuesMap = (Map) mappedProperty;
        valuesMap.put(key, value);
    }

    protected Object growIndexedProperty(String name, Object indexedProperty, int index) throws ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        int length;
        if (indexedProperty instanceof List) {
            List<Object> list = (List) indexedProperty;
            while (index >= list.size()) {
                Class<?> contentType = getDynaClass().getDynaProperty(name).getContentType();
                Object value = null;
                if (contentType != null) {
                    value = createProperty(name + "[" + list.size() + "]", contentType);
                }
                list.add(value);
            }
        }
        if (indexedProperty.getClass().isArray() && index >= (length = Array.getLength(indexedProperty))) {
            Class<?> componentType = indexedProperty.getClass().getComponentType();
            Object newArray = Array.newInstance(componentType, index + 1);
            System.arraycopy(indexedProperty, 0, newArray, 0, length);
            indexedProperty = newArray;
            set(name, indexedProperty);
            int newLength = Array.getLength(indexedProperty);
            for (int i = length; i < newLength; i++) {
                Array.set(indexedProperty, i, createProperty(name + "[" + i + "]", componentType));
            }
        }
        return indexedProperty;
    }

    protected Object createProperty(String name, Class<?> type) {
        if (type == null) {
            return null;
        }
        if (type.isArray() || List.class.isAssignableFrom(type)) {
            return createIndexedProperty(name, type);
        }
        if (Map.class.isAssignableFrom(type)) {
            return createMappedProperty(name, type);
        }
        if (DynaBean.class.isAssignableFrom(type)) {
            return createDynaBeanProperty(name, type);
        }
        if (type.isPrimitive()) {
            return createPrimitiveProperty(name, type);
        }
        if (Number.class.isAssignableFrom(type)) {
            return createNumberProperty(name, type);
        }
        return createOtherProperty(name, type);
    }

    protected Object createIndexedProperty(String name, Class<?> type) throws IllegalAccessException, InstantiationException, NegativeArraySizeException {
        Object indexedProperty;
        if (type == null) {
            indexedProperty = defaultIndexedProperty(name);
        } else if (type.isArray()) {
            indexedProperty = Array.newInstance(type.getComponentType(), 0);
        } else if (List.class.isAssignableFrom(type)) {
            if (type.isInterface()) {
                indexedProperty = defaultIndexedProperty(name);
            } else {
                try {
                    indexedProperty = type.newInstance();
                } catch (Exception ex) {
                    throw new IllegalArgumentException("Error instantiating indexed property of type '" + type.getName() + "' for '" + name + "' " + ex);
                }
            }
        } else {
            throw new IllegalArgumentException("Non-indexed property of type '" + type.getName() + "' for '" + name + OperatorName.SHOW_TEXT_LINE);
        }
        return indexedProperty;
    }

    protected Object createMappedProperty(String name, Class<?> type) throws IllegalAccessException, InstantiationException {
        Object mappedProperty;
        if (type == null || type.isInterface()) {
            mappedProperty = defaultMappedProperty(name);
        } else if (Map.class.isAssignableFrom(type)) {
            try {
                mappedProperty = type.newInstance();
            } catch (Exception ex) {
                throw new IllegalArgumentException("Error instantiating mapped property of type '" + type.getName() + "' for '" + name + "' " + ex);
            }
        } else {
            throw new IllegalArgumentException("Non-mapped property of type '" + type.getName() + "' for '" + name + OperatorName.SHOW_TEXT_LINE);
        }
        return mappedProperty;
    }

    protected Object createDynaBeanProperty(String name, Class<?> type) {
        try {
            return type.newInstance();
        } catch (Exception ex) {
            if (logger().isWarnEnabled()) {
                logger().warn("Error instantiating DynaBean property of type '" + type.getName() + "' for '" + name + "' " + ex);
                return null;
            }
            return null;
        }
    }

    protected Object createPrimitiveProperty(String name, Class<?> type) {
        if (type == Boolean.TYPE) {
            return Boolean.FALSE;
        }
        if (type == Integer.TYPE) {
            return Integer_ZERO;
        }
        if (type == Long.TYPE) {
            return Long_ZERO;
        }
        if (type == Double.TYPE) {
            return Double_ZERO;
        }
        if (type == Float.TYPE) {
            return Float_ZERO;
        }
        if (type == Byte.TYPE) {
            return Byte_ZERO;
        }
        if (type == Short.TYPE) {
            return Short_ZERO;
        }
        if (type == Character.TYPE) {
            return Character_SPACE;
        }
        return null;
    }

    protected Object createNumberProperty(String name, Class<?> type) {
        return null;
    }

    protected Object createOtherProperty(String name, Class<?> type) {
        if (type == Object.class || type == String.class || type == Boolean.class || type == Character.class || Date.class.isAssignableFrom(type)) {
            return null;
        }
        try {
            return type.newInstance();
        } catch (Exception ex) {
            if (logger().isWarnEnabled()) {
                logger().warn("Error instantiating property of type '" + type.getName() + "' for '" + name + "' " + ex);
                return null;
            }
            return null;
        }
    }

    protected Object defaultIndexedProperty(String name) {
        return new ArrayList();
    }

    protected Map<String, Object> defaultMappedProperty(String name) {
        return new HashMap();
    }

    protected boolean isDynaProperty(String name) {
        if (name == null) {
            throw new IllegalArgumentException("No property name specified");
        }
        if (this.dynaClass instanceof LazyDynaClass) {
            return ((LazyDynaClass) this.dynaClass).isDynaProperty(name);
        }
        return this.dynaClass.getDynaProperty(name) != null;
    }

    protected boolean isAssignable(Class<?> dest, Class<?> source) {
        if (dest.isAssignableFrom(source)) {
            return true;
        }
        if (dest == Boolean.TYPE && source == Boolean.class) {
            return true;
        }
        if (dest == Byte.TYPE && source == Byte.class) {
            return true;
        }
        if (dest == Character.TYPE && source == Character.class) {
            return true;
        }
        if (dest == Double.TYPE && source == Double.class) {
            return true;
        }
        if (dest == Float.TYPE && source == Float.class) {
            return true;
        }
        if (dest == Integer.TYPE && source == Integer.class) {
            return true;
        }
        if (dest == Long.TYPE && source == Long.class) {
            return true;
        }
        if (dest == Short.TYPE && source == Short.class) {
            return true;
        }
        return false;
    }

    protected Map<String, Object> newMap() {
        return new HashMap();
    }

    private Log logger() {
        if (this.logger == null) {
            this.logger = LogFactory.getLog((Class<?>) LazyDynaBean.class);
        }
        return this.logger;
    }
}
