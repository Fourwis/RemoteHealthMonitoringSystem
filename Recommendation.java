import java.util.Date;

/**
 * Represents the medical advice provided by the doctor or system.
 */
public class Recommendation {
    private String recommendationID;
    private String text;
    private Date dateIssued;

    public Recommendation(String recommendationID, String text) {
        this.recommendationID = recommendationID;
        this.text = text;
        this.dateIssued = new Date();
    }

    // Method to show the recommendation
    public void showRecommendation() {
        System.out.println(">> DOCTOR RECOMMENDATION: " + text);
    }
}