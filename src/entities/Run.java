package entities;

public class Run extends PhysicalActivity {

    private int kmDistance = 10;

    @Override
    public int CalculateCalories(int durationMinutes, int intensity) {
        return super.CalculateCalories(durationMinutes, intensity) + (kmDistance * 10);
    }
}
