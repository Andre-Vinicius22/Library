package entities;

 public class Taxpayer {
    private String name;
    private double annualIncome;

    public Taxpayer(String name, double annualIncome) {
        this.name = name;
        this.annualIncome = annualIncome;
    }

    public double calculateTax() {
        if (annualIncome <= 30000) {
            return 0;
        } else if (annualIncome <= 80000) {
            return annualIncome * 0.15;
        } else {
            return annualIncome * 0.25;
        }
    }

    public String getName() {
        return name;
    }

    public double getAnnualIncome() {
        return annualIncome;
    }
}
