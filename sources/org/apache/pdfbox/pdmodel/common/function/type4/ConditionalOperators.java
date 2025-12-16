package org.apache.pdfbox.pdmodel.common.function.type4;

import java.util.Stack;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/pdfbox-2.0.30.jar:org/apache/pdfbox/pdmodel/common/function/type4/ConditionalOperators.class */
class ConditionalOperators {
    private ConditionalOperators() {
    }

    /* renamed from: org.apache.pdfbox.pdmodel.common.function.type4.ConditionalOperators$If */
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/pdfbox-2.0.30.jar:org/apache/pdfbox/pdmodel/common/function/type4/ConditionalOperators$If.class */
    static class C0294If implements Operator {
        C0294If() {
        }

        @Override // org.apache.pdfbox.pdmodel.common.function.type4.Operator
        public void execute(ExecutionContext context) {
            Stack<Object> stack = context.getStack();
            InstructionSequence proc = (InstructionSequence) stack.pop();
            Boolean condition = (Boolean) stack.pop();
            if (condition.booleanValue()) {
                proc.execute(context);
            }
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/pdfbox-2.0.30.jar:org/apache/pdfbox/pdmodel/common/function/type4/ConditionalOperators$IfElse.class */
    static class IfElse implements Operator {
        IfElse() {
        }

        @Override // org.apache.pdfbox.pdmodel.common.function.type4.Operator
        public void execute(ExecutionContext context) {
            Stack<Object> stack = context.getStack();
            InstructionSequence proc2 = (InstructionSequence) stack.pop();
            InstructionSequence proc1 = (InstructionSequence) stack.pop();
            Boolean condition = (Boolean) stack.pop();
            if (condition.booleanValue()) {
                proc1.execute(context);
            } else {
                proc2.execute(context);
            }
        }
    }
}
