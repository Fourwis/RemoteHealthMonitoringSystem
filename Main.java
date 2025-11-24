/**
 * Main class to simulate the interactions of the Remote Health Monitoring System (RHMS).
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== RHMS SYSTEM STARTING ===\n");

        // 1. Object Initialization (Setting up the scenario)
        Doctor doctor = new Doctor("DR-01", "Ahmet Yilmaz");
        Patient patient = new Patient("PT-101", "Mehmet Demir", "Hypertension");
        WearableDevice watch = new WearableDevice("PT-101", "Apple Watch Series 6");

        // Establish Association: Patient puts on the device
        patient.setDevice(watch);

        System.out.println("Patient: " + patient.getName() + " is connected.");
        System.out.println("Doctor: " + "Dr. Ahmet Yilmaz" + " is on duty.\n");

        // 2. Scenario 1: Normal Vitals
        System.out.println("--- SCENARIO 1: Normal Readings ---");
        // Device transmits data (Heart Rate: 75 - Normal)
        VitalSignRecord normalRecord = patient.getDevice().transmitData(75, "120/80", 36.5f);
        // Doctor reviews the data
        doctor.reviewRecord(normalRecord);

        System.out.println("\n--------------------------------------\n");

        // 3. Scenario 2: Abnormal Vitals (System Logic Test)
        System.out.println("--- SCENARIO 2: Critical Readings ---");
        // Device transmits data (Heart Rate: 120 - High!)
        VitalSignRecord riskyRecord = patient.getDevice().transmitData(120, "150/100", 38.0f);
        // Doctor reviews -> Should trigger Alert and Recommendation
        doctor.reviewRecord(riskyRecord);
        
        System.out.println("\n=== SIMULATION COMPLETED ===");
    }
}