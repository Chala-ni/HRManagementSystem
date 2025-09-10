package hrmanagementsystem;

public class User {

    private String username;
    private String password;
    private String jobPosition;

    // Constructors
    public User(String username, String password, String jobPosition) {
        this.username = username;
        this.password = password;
        this.jobPosition = jobPosition;
    }

    public User() {
    }

    // Getters and setters
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getJobPosition() {
        return jobPosition;
    }

    public void setJobPosition(String jobPosition) {
        this.jobPosition = jobPosition;
    }

    //method to authenticate user//
    public static String authenticateUser(String filePath, String filename, String enteredUsername, String enteredPassword) {
    // Read user credentials from the file
    String fileData = FileManagementLogic.readFromFile(filePath, filename);
    String[] lines = fileData.split("\n");

    for (String line : lines) {
        String[] parts = line.split(",");
        if (parts.length >= 3) {
            String usernameFromFile = parts[0].split("=")[1].trim(); // Extract username
            String passwordFromFile = parts[1].split("=")[1].trim(); // Extract password
            String jobPositionFromFile = parts[2].split("=")[1].trim(); // Extract job position

            // Check if credentials match
            if (usernameFromFile.equals(enteredUsername) && passwordFromFile.equals(enteredPassword)) {
                // Authentication successful, return job position
                return jobPositionFromFile;
            }
        }
    }
    return null; // Authentication failed
}


    //method to create new account//
    public void createAccount() {
        // Define the file path and filename
        String filePath = "./";
        String filename = "user_data.txt";

        // Save user credentials to the file
        String data = "username=" + getUsername() + ", password=" + getPassword() + ", jobPosition=" + getJobPosition();
        FileManagementLogic.writeToFile(filePath, filename, data);
    }

}
