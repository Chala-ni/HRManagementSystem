
package hrmanagementsystem;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.util.Arrays;
import javax.swing.JTable;
import javax.swing.RowFilter;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;


public class TableModelUtils {

     public static void setCustomTableHeaderRenderer(JTable table) {
        table.getTableHeader().setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

                // Set font, background color, and foreground color
                c.setFont(new Font("Segoe UI", Font.BOLD, 14));
                c.setBackground(new Color(255, 255, 255));
                c.setForeground(new Color(97, 98, 99));

                return c;
            }
        });
    }
   public static int findFirstNonEmptyRow(DefaultTableModel model) {
        // Find the first non-empty row index 
        int insertRow = model.getRowCount(); // Start at the end (assuming empty rows at the bottom)

        // Iterate backwards to find the first non-empty row, excluding the last row (potential blank row)
        for (int i = insertRow - 2; i >= 0; i--) { // Iterate from second-last row to first row
            boolean isEmptyRow = true;
            for (int j = 0; j < model.getColumnCount(); j++) {
                if (model.getValueAt(i, j) != null && !model.getValueAt(i, j).toString().isEmpty()) {
                    isEmptyRow = false;
                    insertRow = i + 1; // Update insertRow to insert after the non-empty row
                    break; // Stop checking columns if any value is not null or empty
                }
            }
            if (!isEmptyRow) {
                break; // Stop searching after finding the first non-empty row
            }
        }

        // Handle empty table or all rows empty
        if (insertRow == model.getRowCount()) {
            insertRow = 0; // Insert at the beginning (empty table or all rows empty)
        }

        return insertRow;
    }

    public static void searchEmployees(JTable table, String searchText) {
    DefaultTableModel model = (DefaultTableModel) table.getModel();
    TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(model);
    table.setRowSorter(sorter);

    // Initialize filters for each column
    RowFilter<DefaultTableModel, Object> idFilter = RowFilter.regexFilter("(?i).*" + searchText + ".*", 0); // ID column
    RowFilter<DefaultTableModel, Object> nameFilter = RowFilter.regexFilter("(?i).*" + searchText + ".*", 1); // Name column
    RowFilter<DefaultTableModel, Object> departmentFilter = RowFilter.regexFilter("(?i).*" + searchText + ".*", 2); // Department column
    RowFilter<DefaultTableModel, Object> designationFilter = RowFilter.regexFilter("(?i).*" + searchText + ".*", 3); // Designation column
    RowFilter<DefaultTableModel, Object> epfFilter = RowFilter.regexFilter("(?i).*" + searchText + ".*", 4); // EPF No column

    // Combine filters using OR operator to search across all columns
    RowFilter<DefaultTableModel, Object> compositeFilter = RowFilter.orFilter(Arrays.asList(idFilter, nameFilter, departmentFilter, designationFilter, epfFilter));

    // Set the composite filter on the sorter
    sorter.setRowFilter(compositeFilter);
}
    
}
