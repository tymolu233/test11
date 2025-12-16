package org.springframework.p009ui.context.support;

import org.springframework.lang.Nullable;
import org.springframework.p009ui.context.HierarchicalThemeSource;
import org.springframework.p009ui.context.Theme;
import org.springframework.p009ui.context.ThemeSource;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/spring-context-5.3.23.jar:org/springframework/ui/context/support/DelegatingThemeSource.class */
public class DelegatingThemeSource implements HierarchicalThemeSource {

    @Nullable
    private ThemeSource parentThemeSource;

    @Override // org.springframework.p009ui.context.HierarchicalThemeSource
    public void setParentThemeSource(@Nullable ThemeSource parentThemeSource) {
        this.parentThemeSource = parentThemeSource;
    }

    @Override // org.springframework.p009ui.context.HierarchicalThemeSource
    @Nullable
    public ThemeSource getParentThemeSource() {
        return this.parentThemeSource;
    }

    @Override // org.springframework.p009ui.context.ThemeSource
    @Nullable
    public Theme getTheme(String themeName) {
        if (this.parentThemeSource != null) {
            return this.parentThemeSource.getTheme(themeName);
        }
        return null;
    }
}
