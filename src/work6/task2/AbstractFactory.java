package work6.task2;

/**
 * Абстрактна фабрика для створення продуктів (таблиць).
 */
public interface AbstractFactory {
    /**
     * Створює перший продукт (таблицю).
     *
     * @return Створена таблиця
     */
    public AbstractProduct createProductA();

    /**
     * Створює другий продукт (таблицю).
     *
     * @return Створена таблиця
     */
    public AbstractProduct createProductB();
}
