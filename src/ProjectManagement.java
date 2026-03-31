import entities.Task;
import entities.UrgentTask;

void main() {

  Task commonTask = new Task("Update documentation", 5);
  System.out.println("--- Common Task ---");
  commonTask.displaySummary();

  System.out.println();

  UrgentTask urgentTask = new UrgentTask("Fix critical server bug", 2, 1);
  System.out.println("--- Urgent Task ---");
  urgentTask.displaySummary();

}