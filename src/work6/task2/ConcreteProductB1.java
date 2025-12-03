package work6.task2;

import java.util.List;
import java.util.Map;

/**
 * Конкретний продукт B1, який є іншою таблицею.
 */
public class ConcreteProductB1 implements AbstractProduct {

    private RelationTable table;

    public ConcreteProductB1() {
        table = new RelationTable("ProductB1", List.of("ColumnA", "ColumnB"));
        Map<String, Object> row1 = Map.of("ColumnA", 5, "ColumnB", 6);
        Map<String, Object> row2 = Map.of("ColumnA", 7, "ColumnB", 8);
        table.addRow(row1);
        table.addRow(row2);
    }

    @Override
    public void display() {
        table.display();
    }
}
