
package hrmanagementsystem;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.DefaultTableModel;


public class Designation {
    private String id;
    private String name;

    public Designation(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    
    public static void saveDesignationData(String filePath, String filename, String id, String name) {
    String data = "ID = " + id + " , Designation Name = " + name;
    FileManagementLogic.writeToFile(filePath, filename, data);
}

public static void loadDesignationData(DefaultTableModel model) {
    String filePath = "./";
    String filename = "designation_data.txt";

    String fileData = FileManagementLogic.readFromFile(filePath, filename);
    String[] lines = fileData.split("\n");

    List<String[]> rows = new ArrayList<>();
    for (String line : lines) {
        String[] data = line.split(",");
        if (data.length > 0) { // Check if the array has at least one element
            if (data.length > 1) { // Check if the array has at least two elements
                String id = data[0].split("=")[1].trim();
                String name = data[1].split("=")[1].trim();
                rows.add(new String[]{id, name});
            }
        }
    }

    for (int i = rows.size() - 1; i >= 0; i--) {
        model.insertRow(0, rows.get(i));
    }
}

public static boolean isDesignationIdUsed(String filePath, String filename, String id) {
    String fileData = FileManagementLogic.readFromFile(filePath, filename);
    String[] lines = fileData.split("\n");
    for (String line : lines) {
        if (line.contains("ID = " + id)) {
            return true;
        }
    }
    return false;
}

public static boolean isDesignationNameUsed(String filePath, String filename, String name) {
    String fileData = FileManagementLogic.readFromFile(filePath, filename);
    String[] lines = fileData.split("\n");
    for (String line : lines) {
        if (line.contains("Designation Name = " + name)) {
            return true;
        }
    }
    return false;
}

    
}
