package work6.task1;

/**
 * Інтерфейс для елементів алгебраїчного виразу.
 * Може бути оператором або операндом.
 */
public interface ExpressionElement {
    /**
     * Обчислює значення виразу для даних змінних.
     *
     * @param variableMap Карта змінних і їхніх значень
     * @return Значення виразу
     */
    double evaluate(VariableMap variableMap);
}
