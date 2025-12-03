package work6;

import work6.task1.*;
import work6.task2.*;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * Основний клас для демонстрації роботи обох завдань:
 * <ul>
 *     <li>Завдання 1: Алгебраїчні вирази з використанням шаблону Builder.</li>
 *     <li>Завдання 2: Прямий добуток таблиць з використанням шаблону Abstract Factory.</li>
 * </ul>
 *
 * Клас обробляє демонстрацію обчислення алгебраїчних виразів та комбінування реляційних таблиць.
 */
public class Main {

    /**
     * Основний метод для запуску обох завдань:
     * 1. Створює і обчислює алгебраїчний вираз (x + 2) * y.
     * 2. Створює дві реляційні таблиці, виконує їх прямий добуток і відображає результат.
     *
     * @param args Аргументи командного рядка (не використовуються в даному випадку).
     */
    public static void main(String[] args) {
        System.out.println("Завдання 1: Алгебраїчний вираз");

        VariableMap variableMap = VariableMap.getInstance();
        variableMap.addVariable("x", 5);
        variableMap.addVariable("y", 10);

        ExpressionElement x = new VariableExpression("x");
        ExpressionElement y = new VariableExpression("y");
        ExpressionElement two = new VariableExpression("2");
        ExpressionElement sum = new CompositeExpression(x, two, "+");
        ExpressionElement composite = new CompositeExpression(sum, y, "*");

        double result = ExpressionEvaluator.evaluateExpression(composite, variableMap);
        System.out.println("Результат виразу: " + result);

        System.out.println("\nЗавдання 2: Прямий добуток таблиць");

        AbstractFactory factory = new ConcreteFactory1();

        AbstractProduct productA = factory.createProductA();
        AbstractProduct productB = factory.createProductB();

        productA.display();
        productB.display();
    }
}
