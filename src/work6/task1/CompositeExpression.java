package work6.task1;

/**
 * Клас для представлення комбінованого виразу (оператор з операндами).
 */
public class CompositeExpression implements ExpressionElement {
    private ExpressionElement left;
    private ExpressionElement right;
    private String operator;

    /**
     * Конструктор для ініціалізації комбінованого виразу.
     *
     * @param left Операнд зліва
     * @param right Операнд справа
     * @param operator Оператор (+, -, *, /)
     */
    public CompositeExpression(ExpressionElement left, ExpressionElement right, String operator) {
        this.left = left;
        this.right = right;
        this.operator = operator;
    }

    /**
     * Обчислює значення комбінованого виразу.
     *
     * @param variableMap Карта змінних і їхніх значень
     * @return Значення виразу
     */
    @Override
    public double evaluate(VariableMap variableMap) {
        double leftValue = left.evaluate(variableMap);
        double rightValue = right.evaluate(variableMap);

        switch (operator) {
            case "+":
                return leftValue + rightValue;
            case "-":
                return leftValue - rightValue;
            case "*":
                return leftValue * rightValue;
            case "/":
                return leftValue / rightValue;
            default:
                throw new UnsupportedOperationException("Operator not supported");
        }
    }
}
