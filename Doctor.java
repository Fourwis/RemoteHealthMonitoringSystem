/**
 * Represents a doctor who monitors patients and reviews records.
 */
public class Doctor {
    private String doctorID;
    private String name;
    
    public Doctor(String doctorID, String name) {
        this.doctorID = doctorID;
        this.name = name;
    }

    /**
     * The doctor reviews the vital sign record.
     * If values are abnormal, an Alert and Recommendation are generated.
     */
    public void reviewRecord(VitalSignRecord record) {
        System.out.println("[Doctor] Dr. " + this.name + " is reviewing: " + record.toString());
        
        // Business Logic: Check for abnormalities
        // Example rule: Heart Rate > 100 is dangerous
        if (record.getHeartRate() > 100) {
            // Create an Alert
            Alert alert = new Alert("AL-99", "High Heart Rate Detected!");
            alert.displayAlert();
            
            // Provide a Recommendation
            provideRecommendation();
        } else {
            System.out.println("[Doctor] Vitals look normal.");
        }
    }

    // Method to issue a recommendation
    public void provideRecommendation() {
        Recommendation rec = new Recommendation("REC-01", "Patient needs to rest and take medication immediately.");
        rec.showRecommendation();
    }
}