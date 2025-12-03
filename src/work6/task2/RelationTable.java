package work6.task2;

import java.util.List;
import java.util.Map;
import java.util.ArrayList;

/**
 * Клас для представлення реляційної таблиці з атрибутами: назва таблиці, стовпці, рядки.
 */
public class RelationTable {
    private String tableName;  // Назва таблиці
    private List<String> columns;  // Стовпці таблиці
    private List<Map<String, Object>> rows;  // Рядки таблиці

    /**
     * Конструктор для створення реляційної таблиці.
     *
     * @param tableName Назва таблиці
     * @param columns Список стовпців таблиці
     */
    public RelationTable(String tableName, List<String> columns) {
        this.tableName = tableName;
        this.columns = columns;
        this.rows = new ArrayList<>();
    }

    /**
     * Додає рядок до таблиці.
     *
     * @param row Рядок для додавання
     */
    public void addRow(Map<String, Object> row) {
        rows.add(row);
    }

    /**
     * Повертає всі записи таблиці.
     *
     * @return Список рядків таблиці
     */
    public List<Map<String, Object>> getRows() {
        return rows;
    }

    /**
     * Виводить таблицю в зручному вигляді.
     */
    public void display() {
        System.out.println("Table: " + tableName);
        for (String column : columns) {
            System.out.print(column + "\t");
        }
        System.out.println();
        for (Map<String, Object> row : rows) {
            for (String column : columns) {
                System.out.print(row.get(column) + "\t");
            }
            System.out.println();
        }
    }
}
