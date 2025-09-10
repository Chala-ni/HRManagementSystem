package hrmanagementsystem;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public class Employee {

    private String department;
    private String designation;
    private String epf;
    private String id;
    private String name;

    public Employee(String department, String designation, String epf, String id, String name) {
        this.department = department;
        this.designation = designation;
        this.epf = epf;
        this.id = id;
        this.name = name;
    }

    // Getters and setters
    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getEpf() {
        return epf;
    }

    public void setEpf(String epf) {
        this.epf = epf;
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

    // Method to save employee data to a file
    public static void saveEmployeeData(String filePath, String filename, String id, String name, String department, String designation, String epf) {
        // Format the employee data
        String employeeData = "ID = " + id + ", Employee Name = " + name + ", Department = " + department + ", Designation = " + designation + ", EPF = " + epf;
       
        // Write employee data to the file using the writeToFile method
        FileManagementLogic.writeToFile(filePath, filename, employeeData);
    }
    
    // Method to load employee data from file and populate the table
    public static void loadEmployeeData(DefaultTableModel model) {
    // Define file path and filename
    String filePath = "./";
    String filename = "employee_data.txt";

    // Read data from file using the readFromFile method
    String fileData = FileManagementLogic.readFromFile(filePath, filename);
    String[] lines = fileData.split("\n");

    List<String[]> rows = new ArrayList<>();
    for (String line : lines) {
        // Split the line into individual data fields
        String[] data = line.split(",");

        // Check if the array has at least 5 elements
        if (data.length >= 5) {
            // Extract data fields
            String id = data[0].split("=")[1].trim();
            String name = data[1].split("=")[1].trim();
            String department = data[2].split("=")[1].trim();
            String designation = data[3].split("=")[1].trim();
            String epf = data[4].split("=")[1].trim();

            // Add the data to the list of rows
            rows.add(new String[]{id, name, department, designation, epf});
        }
    }

    // Add the rows to the table model in reverse order
    for (int i = rows.size() - 1; i >= 0; i--) {
        model.insertRow(0, rows.get(i));
    }
}

    public static boolean isIdUsed(String filePath, String filename, String id) {
        String fileData = FileManagementLogic.readFromFile(filePath, filename);
        return fileData.contains("ID = " + id);
    }

    public static boolean isEpfUsed(String filePath, String filename, String epf) {
        String fileData = FileManagementLogic.readFromFile(filePath, filename);
        return fileData.contains("EPF = " + epf);
    }

}
