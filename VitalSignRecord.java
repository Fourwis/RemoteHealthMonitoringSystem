import java.util.Date;

/**
 * Represents a single health data record measured by the device.
 * Based on the "Vital Sign Record" class in the diagram.
 */
public class VitalSignRecord {
    // Attributes based on the class diagram
    private String recordID;
    private String type;           // e.g., "Routine Check"
    private int heartRate;
    private String bloodPressure;
    private float temperature;
    private Date timestamp;        // Corrected 'tiamestop' to 'timestamp'

    // Constructor
    public VitalSignRecord(String recordID, String type, int heartRate, String bloodPressure, float temperature) {
        this.recordID = recordID;
        this.type = type;
        this.heartRate = heartRate;
        this.bloodPressure = bloodPressure;
        this.temperature = temperature;
        this.timestamp = new Date(); // Sets the current date and time
    }

    // Getters to access private data
    public int getHeartRate() {
        return heartRate;
    }

    public float getTemperature() {
        return temperature;
    }

    @Override
    public String toString() {
        return "Record [" + recordID + "]: HR=" + heartRate + " bpm, BP=" + bloodPressure + ", Temp=" + temperature + "C";
    }
}