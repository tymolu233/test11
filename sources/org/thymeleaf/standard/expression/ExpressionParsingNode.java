package org.thymeleaf.standard.expression;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/thymeleaf-3.0.15.RELEASE.jar:org/thymeleaf/standard/expression/ExpressionParsingNode.class */
final class ExpressionParsingNode {
    private final String input;
    private final Expression expression;

    ExpressionParsingNode(String input) {
        this.input = input.trim();
        this.expression = null;
    }

    ExpressionParsingNode(Expression expression) {
        this.expression = expression;
        this.input = null;
    }

    boolean isInput() {
        return this.input != null;
    }

    boolean isExpression() {
        return this.expression != null;
    }

    boolean isSimpleExpression() {
        return this.expression != null && (this.expression instanceof SimpleExpression);
    }

    boolean ComplexExpression() {
        return this.expression != null && (this.expression instanceof ComplexExpression);
    }

    String getInput() {
        return this.input;
    }

    Expression getExpression() {
        return this.expression;
    }

    public String toString() {
        return isExpression() ? "[" + this.expression.getStringRepresentation() + "]" : this.input;
    }
}
