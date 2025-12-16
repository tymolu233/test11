package org.apache.shiro.mgt;

import org.apache.shiro.subject.Subject;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/shiro-core-1.13.0.jar:org/apache/shiro/mgt/SubjectDAO.class */
public interface SubjectDAO {
    Subject save(Subject subject);

    void delete(Subject subject);
}
