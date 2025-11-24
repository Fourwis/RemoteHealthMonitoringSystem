/**
 * Represents a patient in the hospital system.
 */
public class Patient {
    private String patientID;
    private String name;
    private String chronicCondition; // e.g., Hypertension, Diabetes
    
    // Association: A patient 'uses' a wearable device
    private WearableDevice device; 

    public Patient(String patientID, String name, String chronicCondition) {
        this.patientID = patientID;
        this.name = name;
        this.chronicCondition = chronicCondition;
    }

    // Setter to assign a device to the patient
    public void setDevice(WearableDevice device) {
        this.device = device;
    }

    public String getName() {
        return name;
    }
    
    // Getter to access the patient's device
    public WearableDevice getDevice() {
        return device;
    }
}