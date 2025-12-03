package work6.task1;

/**
 * Листовий елемент, що представляє змінну у виразі.
 */
public class VariableExpression implements ExpressionElement {
    private String variable;

    /**
     * Конструктор для ініціалізації змінної.
     *
     * @param variable Назва змінної
     */
    public VariableExpression(String variable) {
        this.variable = variable;
    }

    /**
     * Обчислює значення змінної.
     *
     * @param variableMap Карта змінних і їхніх значень
     * @return Значення змінної
     */
    @Override
    public double evaluate(VariableMap variableMap) {
        return variableMap.getValue(variable);
    }
}
