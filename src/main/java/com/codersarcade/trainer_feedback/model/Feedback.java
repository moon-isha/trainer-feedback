package com.codersarcade.trainer_feedback.model;
/**
 * Feedback model holds the scores for the trainer feedback.
 * Parameters:
 * - trainerName: name of the Trainer
 * - submittedBy: name of the student providing the feedback
 * - topics: score for Topics Covered (Integer)
 * - concepts: score for Concepts (Integer)
 * - interaction: score for Interaction (Integer)
 * - delivery: score for Delivery (Integer)
 * - overallRating: computed average of the three scores (Float)
 */
public class Feedback {
    private String trainerName;
    private String submittedBy;
    private int topics;
    private int concepts;
    private int interaction;
    private int delivery;
    private float overallRating;

    // Add getters and setters
    public String getTrainerName() { return trainerName; }
    public void setTrainerName(String trainerName) { this.trainerName = trainerName; }

    public String getSubmittedBy() { return submittedBy; }
    public void setSubmittedBy(String submittedBy) { this.submittedBy = submittedBy; }

    public int getDelivery() {
        return delivery;
    }

    public void setDelivery(int delivery) {
        this.delivery = delivery;
    }
    // Constructors
    public Feedback() {}

    public Feedback(int topics, int concepts, int interaction, int delivery, String trainerName, String submittedBy) {
        this.topics = topics;
        this.concepts = concepts;
        this.interaction = interaction;
        this.delivery = delivery;
        this.trainerName = trainerName;
        this.submittedBy = submittedBy;
        calculateOverallRating();
    }

    // Getters and Setters
    public int getTopics() {
        return topics;
    }

    public void setTopics(int topics) {
        this.topics = topics;
        calculateOverallRating();
    }

    public int getConcepts() {
        return concepts;
    }

    public void setConcepts(int concepts) {
        this.concepts = concepts;
        calculateOverallRating();
    }

    public int getInteraction() {
        return interaction;
    }

    public void setInteraction(int interaction) {
        this.interaction = interaction;
        calculateOverallRating();
    }

    public float getOverallRating() {
        return overallRating;
    }

    // Calculate the overall rating as an average of the three scores
    private void calculateOverallRating() {
        // To avoid division by zero, make sure each field is set first. Here, we assume valid values.
        this.overallRating = (topics + concepts + interaction + delivery) / 4.0f;
    }
}
