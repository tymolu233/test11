package org.apache.pdfbox.pdmodel.common.function.type4;

import ch.qos.logback.core.joran.util.beans.BeanUtil;
import java.util.HashMap;
import java.util.Map;
import org.apache.pdfbox.pdmodel.common.function.type4.ArithmeticOperators;
import org.apache.pdfbox.pdmodel.common.function.type4.BitwiseOperators;
import org.apache.pdfbox.pdmodel.common.function.type4.ConditionalOperators;
import org.apache.pdfbox.pdmodel.common.function.type4.RelationalOperators;
import org.apache.pdfbox.pdmodel.common.function.type4.StackOperators;
import org.springframework.beans.factory.xml.BeanDefinitionParserDelegate;
import org.thymeleaf.standard.processor.StandardIfTagProcessor;

/* loaded from: DocToolkit-0.0.1-SNAPSHOT.jar:BOOT-INF/lib/pdfbox-2.0.30.jar:org/apache/pdfbox/pdmodel/common/function/type4/Operators.class */
public class Operators {
    private static final Operator ABS = new ArithmeticOperators.Abs();
    private static final Operator ADD = new ArithmeticOperators.Add();
    private static final Operator ATAN = new ArithmeticOperators.Atan();
    private static final Operator CEILING = new ArithmeticOperators.Ceiling();
    private static final Operator COS = new ArithmeticOperators.Cos();
    private static final Operator CVI = new ArithmeticOperators.Cvi();
    private static final Operator CVR = new ArithmeticOperators.Cvr();
    private static final Operator DIV = new ArithmeticOperators.Div();
    private static final Operator EXP = new ArithmeticOperators.Exp();
    private static final Operator FLOOR = new ArithmeticOperators.Floor();
    private static final Operator IDIV = new ArithmeticOperators.IDiv();

    /* renamed from: LN */
    private static final Operator f416LN = new ArithmeticOperators.C0291Ln();
    private static final Operator LOG = new ArithmeticOperators.Log();
    private static final Operator MOD = new ArithmeticOperators.Mod();
    private static final Operator MUL = new ArithmeticOperators.Mul();
    private static final Operator NEG = new ArithmeticOperators.Neg();
    private static final Operator ROUND = new ArithmeticOperators.Round();
    private static final Operator SIN = new ArithmeticOperators.Sin();
    private static final Operator SQRT = new ArithmeticOperators.Sqrt();
    private static final Operator SUB = new ArithmeticOperators.Sub();
    private static final Operator TRUNCATE = new ArithmeticOperators.Truncate();
    private static final Operator AND = new BitwiseOperators.And();
    private static final Operator BITSHIFT = new BitwiseOperators.Bitshift();

    /* renamed from: EQ */
    private static final Operator f417EQ = new RelationalOperators.C0297Eq();
    private static final Operator FALSE = new BitwiseOperators.False();

    /* renamed from: GE */
    private static final Operator f418GE = new RelationalOperators.C0298Ge();

    /* renamed from: GT */
    private static final Operator f419GT = new RelationalOperators.C0299Gt();

    /* renamed from: LE */
    private static final Operator f420LE = new RelationalOperators.C0300Le();

    /* renamed from: LT */
    private static final Operator f421LT = new RelationalOperators.C0301Lt();

    /* renamed from: NE */
    private static final Operator f422NE = new RelationalOperators.C0302Ne();
    private static final Operator NOT = new BitwiseOperators.Not();

    /* renamed from: OR */
    private static final Operator f423OR = new BitwiseOperators.C0293Or();
    private static final Operator TRUE = new BitwiseOperators.True();
    private static final Operator XOR = new BitwiseOperators.Xor();

    /* renamed from: IF */
    private static final Operator f424IF = new ConditionalOperators.C0294If();
    private static final Operator IFELSE = new ConditionalOperators.IfElse();
    private static final Operator COPY = new StackOperators.Copy();
    private static final Operator DUP = new StackOperators.Dup();
    private static final Operator EXCH = new StackOperators.Exch();
    private static final Operator INDEX = new StackOperators.Index();
    private static final Operator POP = new StackOperators.Pop();
    private static final Operator ROLL = new StackOperators.Roll();
    private final Map<String, Operator> operators = new HashMap();

    public Operators() {
        this.operators.put(BeanUtil.PREFIX_ADDER, ADD);
        this.operators.put("abs", ABS);
        this.operators.put("atan", ATAN);
        this.operators.put("ceiling", CEILING);
        this.operators.put("cos", COS);
        this.operators.put("cvi", CVI);
        this.operators.put("cvr", CVR);
        this.operators.put("div", DIV);
        this.operators.put("exp", EXP);
        this.operators.put("floor", FLOOR);
        this.operators.put("idiv", IDIV);
        this.operators.put("ln", f416LN);
        this.operators.put("log", LOG);
        this.operators.put("mod", MOD);
        this.operators.put("mul", MUL);
        this.operators.put("neg", NEG);
        this.operators.put("round", ROUND);
        this.operators.put("sin", SIN);
        this.operators.put("sqrt", SQRT);
        this.operators.put("sub", SUB);
        this.operators.put("truncate", TRUNCATE);
        this.operators.put("and", AND);
        this.operators.put("bitshift", BITSHIFT);
        this.operators.put("eq", f417EQ);
        this.operators.put("false", FALSE);
        this.operators.put("ge", f418GE);
        this.operators.put("gt", f419GT);
        this.operators.put("le", f420LE);
        this.operators.put("lt", f421LT);
        this.operators.put("ne", f422NE);
        this.operators.put("not", NOT);
        this.operators.put("or", f423OR);
        this.operators.put("true", TRUE);
        this.operators.put("xor", XOR);
        this.operators.put(StandardIfTagProcessor.ATTR_NAME, f424IF);
        this.operators.put("ifelse", IFELSE);
        this.operators.put("copy", COPY);
        this.operators.put("dup", DUP);
        this.operators.put("exch", EXCH);
        this.operators.put(BeanDefinitionParserDelegate.INDEX_ATTRIBUTE, INDEX);
        this.operators.put("pop", POP);
        this.operators.put("roll", ROLL);
    }

    public Operator getOperator(String operatorName) {
        return this.operators.get(operatorName);
    }
}
