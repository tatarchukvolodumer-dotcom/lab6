package work6.task1;

import java.util.HashMap;
import java.util.Map;

/**
 * Клас для збереження змінних і їхніх значень.
 * Забезпечує доступ до змінних та їхніх значень.
 */
public class VariableMap {
    private static VariableMap instance;
    private Map<String, Double> variables;

    /**
     * Приватний конструктор для ініціалізації карти змінних.
     */
    private VariableMap() {
        variables = new HashMap<>();
    }

    /**
     * Отримує єдиний екземпляр карти змінних.
     *
     * @return екземпляр карти змінних
     */
    public static VariableMap getInstance() {
        if (instance == null) {
            instance = new VariableMap();
        }
        return instance;
    }

    /**
     * Додає змінну в карту змінних.
     *
     * @param name Назва змінної
     * @param value Значення змінної
     */
    public void addVariable(String name, double value) {
        variables.put(name, value);
    }

    /**
     * Отримує значення змінної з карти змінних.
     *
     * @param name Назва змінної
     * @return Значення змінної
     */
    public double getValue(String name) {
        return variables.getOrDefault(name, 0.0);
    }
}
