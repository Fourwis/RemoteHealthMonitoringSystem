import java.util.Date;

/**
 * Represents an alert generated when vital signs are abnormal.
 */
public class Alert {
    private String alertID;
    private String message;
    private String status; // e.g., "Active", "Resolved"
    private Date timestamp;

    public Alert(String alertID, String message) {
        this.alertID = alertID;
        this.message = message;
        this.status = "Active";
        this.timestamp = new Date();
    }

    // Method to display the alert details to the console
    public void displayAlert() {
        System.out.println("!!! SYSTEM ALERT [" + timestamp + "]: " + message + " !!!");
    }
}