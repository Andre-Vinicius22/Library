package entities;

public class Task {
    protected String description;
    protected int estimatedHours;

    public Task(String description, int estimatedHours) {
        this.description = description;
        this.estimatedHours = estimatedHours;
    }

    public void displaySummary() {
        System.out.println("Task: " + description);
        System.out.println("Estimated Time: " + estimatedHours + " hours");
    }
}