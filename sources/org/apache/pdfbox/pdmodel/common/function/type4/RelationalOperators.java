package org.apache.pdfbox.pdmodel.common.function.type4;

import java.util.Stack;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/pdfbox-2.0.30.jar:org/apache/pdfbox/pdmodel/common/function/type4/RelationalOperators.class */
class RelationalOperators {
    private RelationalOperators() {
    }

    /* renamed from: org.apache.pdfbox.pdmodel.common.function.type4.RelationalOperators$Eq */
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/pdfbox-2.0.30.jar:org/apache/pdfbox/pdmodel/common/function/type4/RelationalOperators$Eq.class */
    static class C0297Eq implements Operator {
        C0297Eq() {
        }

        @Override // org.apache.pdfbox.pdmodel.common.function.type4.Operator
        public void execute(ExecutionContext context) {
            Stack<Object> stack = context.getStack();
            Object op2 = stack.pop();
            Object op1 = stack.pop();
            boolean result = isEqual(op1, op2);
            stack.push(Boolean.valueOf(result));
        }

        protected boolean isEqual(Object op1, Object op2) {
            boolean result;
            if ((op1 instanceof Number) && (op2 instanceof Number)) {
                Number num1 = (Number) op1;
                Number num2 = (Number) op2;
                result = num1.floatValue() == num2.floatValue();
            } else {
                result = op1.equals(op2);
            }
            return result;
        }
    }

    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/pdfbox-2.0.30.jar:org/apache/pdfbox/pdmodel/common/function/type4/RelationalOperators$AbstractNumberComparisonOperator.class */
    private static abstract class AbstractNumberComparisonOperator implements Operator {
        protected abstract boolean compare(Number number, Number number2);

        private AbstractNumberComparisonOperator() {
        }

        @Override // org.apache.pdfbox.pdmodel.common.function.type4.Operator
        public void execute(ExecutionContext context) {
            Stack<Object> stack = context.getStack();
            Object op2 = stack.pop();
            Object op1 = stack.pop();
            Number num1 = (Number) op1;
            Number num2 = (Number) op2;
            boolean result = compare(num1, num2);
            stack.push(Boolean.valueOf(result));
        }
    }

    /* renamed from: org.apache.pdfbox.pdmodel.common.function.type4.RelationalOperators$Ge */
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/pdfbox-2.0.30.jar:org/apache/pdfbox/pdmodel/common/function/type4/RelationalOperators$Ge.class */
    static class C0298Ge extends AbstractNumberComparisonOperator {
        C0298Ge() {
            super();
        }

        @Override // org.apache.pdfbox.pdmodel.common.function.type4.RelationalOperators.AbstractNumberComparisonOperator
        protected boolean compare(Number num1, Number num2) {
            return num1.floatValue() >= num2.floatValue();
        }
    }

    /* renamed from: org.apache.pdfbox.pdmodel.common.function.type4.RelationalOperators$Gt */
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/pdfbox-2.0.30.jar:org/apache/pdfbox/pdmodel/common/function/type4/RelationalOperators$Gt.class */
    static class C0299Gt extends AbstractNumberComparisonOperator {
        C0299Gt() {
            super();
        }

        @Override // org.apache.pdfbox.pdmodel.common.function.type4.RelationalOperators.AbstractNumberComparisonOperator
        protected boolean compare(Number num1, Number num2) {
            return num1.floatValue() > num2.floatValue();
        }
    }

    /* renamed from: org.apache.pdfbox.pdmodel.common.function.type4.RelationalOperators$Le */
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/pdfbox-2.0.30.jar:org/apache/pdfbox/pdmodel/common/function/type4/RelationalOperators$Le.class */
    static class C0300Le extends AbstractNumberComparisonOperator {
        C0300Le() {
            super();
        }

        @Override // org.apache.pdfbox.pdmodel.common.function.type4.RelationalOperators.AbstractNumberComparisonOperator
        protected boolean compare(Number num1, Number num2) {
            return num1.floatValue() <= num2.floatValue();
        }
    }

    /* renamed from: org.apache.pdfbox.pdmodel.common.function.type4.RelationalOperators$Lt */
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/pdfbox-2.0.30.jar:org/apache/pdfbox/pdmodel/common/function/type4/RelationalOperators$Lt.class */
    static class C0301Lt extends AbstractNumberComparisonOperator {
        C0301Lt() {
            super();
        }

        @Override // org.apache.pdfbox.pdmodel.common.function.type4.RelationalOperators.AbstractNumberComparisonOperator
        protected boolean compare(Number num1, Number num2) {
            return num1.floatValue() < num2.floatValue();
        }
    }

    /* renamed from: org.apache.pdfbox.pdmodel.common.function.type4.RelationalOperators$Ne */
    /* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/pdfbox-2.0.30.jar:org/apache/pdfbox/pdmodel/common/function/type4/RelationalOperators$Ne.class */
    static class C0302Ne extends C0297Eq {
        C0302Ne() {
        }

        @Override // org.apache.pdfbox.pdmodel.common.function.type4.RelationalOperators.C0297Eq
        protected boolean isEqual(Object op1, Object op2) {
            boolean result = super.isEqual(op1, op2);
            return !result;
        }
    }
}
