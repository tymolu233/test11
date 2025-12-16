package org.apache.shiro.config;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.UnsupportedEncodingException;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import org.apache.shiro.p006io.ResourceUtils;
import org.apache.shiro.util.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX WARN: Classes with same name are omitted:
  DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-config-core-1.13.0.jar:org/apache/shiro/config/Ini.class
  DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-config-ogdl-1.13.0.jar:org/apache/shiro/config/Ini.class
 */
/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/config/Ini.class */
public class Ini implements Map<String, Section> {
    private static final transient Logger log = LoggerFactory.getLogger((Class<?>) Ini.class);
    public static final String DEFAULT_SECTION_NAME = "";
    public static final String DEFAULT_CHARSET_NAME = "UTF-8";
    public static final String COMMENT_POUND = "#";
    public static final String COMMENT_SEMICOLON = ";";
    public static final String SECTION_PREFIX = "[";
    public static final String SECTION_SUFFIX = "]";
    protected static final char ESCAPE_TOKEN = '\\';
    private final Map<String, Section> sections;

    public Ini() {
        this.sections = new LinkedHashMap();
    }

    public Ini(Ini defaults) {
        this();
        if (defaults == null) {
            throw new NullPointerException("Defaults cannot be null.");
        }
        for (Section section : defaults.getSections()) {
            Section copy = new Section(section);
            this.sections.put(section.getName(), copy);
        }
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        Collection<Section> sections = this.sections.values();
        if (!sections.isEmpty()) {
            for (Section section : sections) {
                if (!section.isEmpty()) {
                    return false;
                }
            }
            return true;
        }
        return true;
    }

    public Set<String> getSectionNames() {
        return Collections.unmodifiableSet(this.sections.keySet());
    }

    public Collection<Section> getSections() {
        return Collections.unmodifiableCollection(this.sections.values());
    }

    public Section getSection(String sectionName) {
        String name = cleanName(sectionName);
        return this.sections.get(name);
    }

    public Section addSection(String sectionName) {
        String name = cleanName(sectionName);
        Section section = getSection(name);
        if (section == null) {
            section = new Section(name);
            this.sections.put(name, section);
        }
        return section;
    }

    public Section removeSection(String sectionName) {
        String name = cleanName(sectionName);
        return this.sections.remove(name);
    }

    private static String cleanName(String sectionName) {
        String name = StringUtils.clean(sectionName);
        if (name == null) {
            log.trace("Specified name was null or empty.  Defaulting to the default section (name = \"\")");
            name = "";
        }
        return name;
    }

    public void setSectionProperty(String sectionName, String propertyName, String propertyValue) {
        String name = cleanName(sectionName);
        Section section = getSection(name);
        if (section == null) {
            section = addSection(name);
        }
        section.put(propertyName, propertyValue);
    }

    public String getSectionProperty(String sectionName, String propertyName) {
        Section section = getSection(sectionName);
        if (section != null) {
            return section.get((Object) propertyName);
        }
        return null;
    }

    public String getSectionProperty(String sectionName, String propertyName, String defaultValue) {
        String value = getSectionProperty(sectionName, propertyName);
        return value != null ? value : defaultValue;
    }

    public static Ini fromResourcePath(String resourcePath) throws ConfigurationException {
        if (!StringUtils.hasLength(resourcePath)) {
            throw new IllegalArgumentException("Resource Path argument cannot be null or empty.");
        }
        Ini ini = new Ini();
        ini.loadFromPath(resourcePath);
        return ini;
    }

    public void loadFromPath(String resourcePath) throws ConfigurationException {
        try {
            InputStream is = ResourceUtils.getInputStreamForPath(resourcePath);
            load(is);
        } catch (IOException e) {
            throw new ConfigurationException(e);
        }
    }

    public void load(String iniConfig) throws ConfigurationException {
        load(new Scanner(iniConfig));
    }

    public void load(InputStream is) throws ConfigurationException {
        if (is == null) {
            throw new NullPointerException("InputStream argument cannot be null.");
        }
        try {
            InputStreamReader isr = new InputStreamReader(is, "UTF-8");
            load(isr);
        } catch (UnsupportedEncodingException e) {
            throw new ConfigurationException(e);
        }
    }

    public void load(Reader reader) {
        Scanner scanner = new Scanner(reader);
        try {
            load(scanner);
        } finally {
            try {
                scanner.close();
            } catch (Exception e) {
                log.debug("Unable to cleanly close the InputStream scanner.  Non-critical - ignoring.", (Throwable) e);
            }
        }
    }

    public void merge(Map<String, Section> m) {
        if (m != null) {
            for (Map.Entry<String, Section> entry : m.entrySet()) {
                Section section = getSection(entry.getKey());
                if (section == null) {
                    section = addSection(entry.getKey());
                }
                section.putAll(entry.getValue());
            }
        }
    }

    private void addSection(String name, StringBuilder content) {
        if (content.length() > 0) {
            String contentString = content.toString();
            String cleaned = StringUtils.clean(contentString);
            if (cleaned != null) {
                Section section = new Section(name, contentString);
                if (!section.isEmpty()) {
                    this.sections.put(name, section);
                }
            }
        }
    }

    public void load(Scanner scanner) {
        String sectionName = "";
        StringBuilder sectionContent = new StringBuilder();
        while (scanner.hasNextLine()) {
            String rawLine = scanner.nextLine();
            String line = StringUtils.clean(rawLine);
            if (line != null && !line.startsWith("#") && !line.startsWith(COMMENT_SEMICOLON)) {
                String newSectionName = getSectionName(line);
                if (newSectionName != null) {
                    addSection(sectionName, sectionContent);
                    sectionContent = new StringBuilder();
                    sectionName = newSectionName;
                    if (log.isDebugEnabled()) {
                        log.debug("Parsing [" + sectionName + "]");
                    }
                } else {
                    sectionContent.append(rawLine).append("\n");
                }
            }
        }
        addSection(sectionName, sectionContent);
    }

    protected static boolean isSectionHeader(String line) {
        String s = StringUtils.clean(line);
        return s != null && s.startsWith("[") && s.endsWith("]");
    }

    protected static String getSectionName(String line) {
        String s = StringUtils.clean(line);
        if (isSectionHeader(s)) {
            return cleanName(s.substring(1, s.length() - 1));
        }
        return null;
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        if (obj instanceof Ini) {
            Ini ini = (Ini) obj;
            return this.sections.equals(ini.sections);
        }
        return false;
    }

    @Override // java.util.Map
    public int hashCode() {
        return this.sections.hashCode();
    }

    public String toString() {
        if (this.sections == null || this.sections.isEmpty()) {
            return "<empty INI>";
        }
        StringBuilder sb = new StringBuilder("sections=");
        int i = 0;
        for (Section section : this.sections.values()) {
            if (i > 0) {
                sb.append(",");
            }
            sb.append(section.toString());
            i++;
        }
        return sb.toString();
    }

    @Override // java.util.Map
    public int size() {
        return this.sections.size();
    }

    @Override // java.util.Map
    public boolean containsKey(Object key) {
        return this.sections.containsKey(key);
    }

    @Override // java.util.Map
    public boolean containsValue(Object value) {
        return this.sections.containsValue(value);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Map
    public Section get(Object key) {
        return this.sections.get(key);
    }

    @Override // java.util.Map
    public Section put(String key, Section value) {
        return this.sections.put(key, value);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Map
    public Section remove(Object key) {
        return this.sections.remove(key);
    }

    @Override // java.util.Map
    public void putAll(Map<? extends String, ? extends Section> m) {
        this.sections.putAll(m);
    }

    @Override // java.util.Map
    public void clear() {
        this.sections.clear();
    }

    @Override // java.util.Map
    public Set<String> keySet() {
        return Collections.unmodifiableSet(this.sections.keySet());
    }

    @Override // java.util.Map
    public Collection<Section> values() {
        return Collections.unmodifiableCollection(this.sections.values());
    }

    @Override // java.util.Map
    public Set<Map.Entry<String, Section>> entrySet() {
        return Collections.unmodifiableSet(this.sections.entrySet());
    }

    /* JADX WARN: Classes with same name are omitted:
  DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-config-core-1.13.0.jar:org/apache/shiro/config/Ini$Section.class
  DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-config-ogdl-1.13.0.jar:org/apache/shiro/config/Ini$Section.class
 */
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/config/Ini$Section.class */
    public static class Section implements Map<String, String> {
        private final String name;
        private final Map<String, String> props;

        private Section(String name) {
            if (name == null) {
                throw new NullPointerException("name");
            }
            this.name = name;
            this.props = new LinkedHashMap();
        }

        private Section(String name, String sectionContent) {
            Map<String, String> props;
            if (name == null) {
                throw new NullPointerException("name");
            }
            this.name = name;
            if (StringUtils.hasText(sectionContent)) {
                props = toMapProps(sectionContent);
            } else {
                props = new LinkedHashMap<>();
            }
            if (props != null) {
                this.props = props;
            } else {
                this.props = new LinkedHashMap();
            }
        }

        private Section(Section defaults) {
            this(defaults.getName());
            putAll(defaults.props);
        }

        protected static boolean isContinued(String line) {
            if (!StringUtils.hasText(line)) {
                return false;
            }
            int length = line.length();
            int backslashCount = 0;
            for (int i = length - 1; i > 0 && line.charAt(i) == '\\'; i--) {
                backslashCount++;
            }
            return backslashCount % 2 != 0;
        }

        private static boolean isKeyValueSeparatorChar(char c) {
            return Character.isWhitespace(c) || c == ':' || c == '=';
        }

        private static boolean isCharEscaped(CharSequence s, int index) {
            return index > 0 && s.charAt(index) == '\\';
        }

        protected static String[] splitKeyValue(String keyValueLine) {
            String line = StringUtils.clean(keyValueLine);
            if (line == null) {
                return null;
            }
            StringBuilder keyBuffer = new StringBuilder();
            StringBuilder valueBuffer = new StringBuilder();
            boolean buildingKey = true;
            for (int i = 0; i < line.length(); i++) {
                char c = line.charAt(i);
                if (buildingKey) {
                    if (isKeyValueSeparatorChar(c) && !isCharEscaped(line, i) && !isCharEscaped(line, i - 1)) {
                        buildingKey = false;
                    } else if (!isCharEscaped(line, i)) {
                        keyBuffer.append(c);
                    }
                } else if (valueBuffer.length() != 0 || !isKeyValueSeparatorChar(c) || isCharEscaped(line, i)) {
                    valueBuffer.append(c);
                }
            }
            String key = StringUtils.clean(keyBuffer.toString());
            String value = StringUtils.clean(valueBuffer.toString());
            if (key != null && value != null) {
                Ini.log.trace("Discovered key/value pair: {} = {}", key, value);
                return new String[]{key, value};
            }
            throw new IllegalArgumentException("Line argument must contain a key and a value.  Only one string token was found.");
        }

        private static Map<String, String> toMapProps(String content) {
            Map<String, String> props = new LinkedHashMap<>();
            StringBuilder lineBuffer = new StringBuilder();
            Scanner scanner = new Scanner(content);
            while (scanner.hasNextLine()) {
                String line = StringUtils.clean(scanner.nextLine());
                if (isContinued(line)) {
                    lineBuffer.append(line.substring(0, line.length() - 1));
                } else {
                    lineBuffer.append(line);
                    String line2 = lineBuffer.toString();
                    lineBuffer = new StringBuilder();
                    String[] kvPair = splitKeyValue(line2);
                    props.put(kvPair[0], kvPair[1]);
                }
            }
            return props;
        }

        public String getName() {
            return this.name;
        }

        @Override // java.util.Map
        public void clear() {
            this.props.clear();
        }

        @Override // java.util.Map
        public boolean containsKey(Object key) {
            return this.props.containsKey(key);
        }

        @Override // java.util.Map
        public boolean containsValue(Object value) {
            return this.props.containsValue(value);
        }

        @Override // java.util.Map
        public Set<Map.Entry<String, String>> entrySet() {
            return this.props.entrySet();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Map
        public String get(Object key) {
            return this.props.get(key);
        }

        @Override // java.util.Map
        public boolean isEmpty() {
            return this.props.isEmpty();
        }

        @Override // java.util.Map
        public Set<String> keySet() {
            return this.props.keySet();
        }

        @Override // java.util.Map
        public String put(String key, String value) {
            return this.props.put(key, value);
        }

        @Override // java.util.Map
        public void putAll(Map<? extends String, ? extends String> m) {
            this.props.putAll(m);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Map
        public String remove(Object key) {
            return this.props.remove(key);
        }

        @Override // java.util.Map
        public int size() {
            return this.props.size();
        }

        @Override // java.util.Map
        public Collection<String> values() {
            return this.props.values();
        }

        public String toString() {
            String name = getName();
            if ("".equals(name)) {
                return "<default>";
            }
            return name;
        }

        @Override // java.util.Map
        public boolean equals(Object obj) {
            if (obj instanceof Section) {
                Section other = (Section) obj;
                return getName().equals(other.getName()) && this.props.equals(other.props);
            }
            return false;
        }

        @Override // java.util.Map
        public int hashCode() {
            return (this.name.hashCode() * 31) + this.props.hashCode();
        }
    }
}
