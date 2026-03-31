package entities;

public class UrgentTask extends Task {
    private int deadlineDays;

    public UrgentTask(String description, int estimatedHours, int deadlineDays) {
        super(description, estimatedHours);
        this.deadlineDays = deadlineDays;
    }

    @Override
    public void displaySummary() {
        super.displaySummary();
        System.out.println("ALERT: THIS IS AN URGENT TASK! DEADLINE: " + deadlineDays + " DAYS.");
    }
}