import entities.PhysicalActivity;
import entities.Run;

void main() {

    PhysicalActivity walking = new PhysicalActivity();
    Run run = new Run();

    System.out.println("Caminhada...");
    System.out.println(walking.CalculateCalories(15, 2));
    System.out.println(" ");
    System.out.println("Corrida...");
    System.out.println(run.CalculateCalories(15, 2));
    System.out.println(" ");
}