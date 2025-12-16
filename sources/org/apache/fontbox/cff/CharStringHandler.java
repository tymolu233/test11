package org.apache.fontbox.cff;

import java.util.ArrayList;
import java.util.List;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/fontbox-2.0.30.jar:org/apache/fontbox/cff/CharStringHandler.class */
public abstract class CharStringHandler {
    public abstract List<Number> handleCommand(List<Number> list, CharStringCommand charStringCommand);

    public List<Number> handleSequence(List<Object> sequence) {
        List<Number> numbers = new ArrayList<>();
        for (Object obj : sequence) {
            if (obj instanceof CharStringCommand) {
                List<Number> results = handleCommand(numbers, (CharStringCommand) obj);
                numbers.clear();
                if (results != null) {
                    numbers.addAll(results);
                }
            } else {
                numbers.add((Number) obj);
            }
        }
        return numbers;
    }
}
