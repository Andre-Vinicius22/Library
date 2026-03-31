package entities;

public class PhysicalActivity {
    protected int durationMinutes;
    protected int intensity;

    public int CalculateCalories(int durationMinutes, int intensity) {
            int result = durationMinutes * intensity * 5;
            System.out.print("O total de calorias queimadas foram: ");
            return result;
    }

}
