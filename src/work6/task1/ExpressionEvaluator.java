package work6.task1;

/**
 * Клас для обчислення значень виразів.
 */
public class ExpressionEvaluator {
    /**
     * Обчислює вираз за допомогою переданого виразу і карти змінних.
     *
     * @param expression Вираз для обчислення
     * @param variableMap Карта змінних і їхніх значень
     * @return Результат обчислення
     */
    public static double evaluateExpression(ExpressionElement expression, VariableMap variableMap) {
        return expression.evaluate(variableMap);
    }
}
