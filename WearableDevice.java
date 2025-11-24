/**
 * Represents the wearable device (e.g., Smart Watch) used by the patient.
 */
public class WearableDevice {
    private String patientID;
    private String name; // Device name

    public WearableDevice(String patientID, String name) {
        this.patientID = patientID;
        this.name = name;
    }

    /**
     * Simulates measuring vital signs and creating a record.
     * In a real app, this would read from sensors.
     */
    public VitalSignRecord transmitData(int hr, String bp, float temp) {
        System.out.println("[Device] " + this.name + " is measuring vital signs...");
        
        // Create and return a new VitalSignRecord object
        return new VitalSignRecord("REC-" + System.currentTimeMillis(), "Routine", hr, bp, temp);
    }
}