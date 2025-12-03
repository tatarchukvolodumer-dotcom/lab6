package work6.task2;

/**
 * Конкретна фабрика для створення продуктів (таблиць).
 */
public class ConcreteFactory1 implements AbstractFactory {

    @Override
    public AbstractProduct createProductA() {
        return new ConcreteProductA1();
    }

    @Override
    public AbstractProduct createProductB() {
        return new ConcreteProductB1();
    }
}
