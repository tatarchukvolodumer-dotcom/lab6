package work6.task2;

import java.util.List;
import java.util.Map;

/**
 * Конкретний продукт A1, який є таблицею.
 */
public class ConcreteProductA1 implements AbstractProduct {

    private RelationTable table;

    public ConcreteProductA1() {
        table = new RelationTable("ProductA1", List.of("Column1", "Column2"));
        Map<String, Object> row1 = Map.of("Column1", 1, "Column2", 2);
        Map<String, Object> row2 = Map.of("Column1", 3, "Column2", 4);
        table.addRow(row1);
        table.addRow(row2);
    }

    @Override
    public void display() {
        table.display();
    }
}
