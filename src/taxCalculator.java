import entities.Taxpayer;
import java.util.Scanner;

void main() {
  Locale.setDefault(Locale.US);
  Scanner scanner = new Scanner(System.in);

  System.out.print("Enter the name: ");
  String name = scanner.nextLine();

  System.out.print("Enter the annual income: ");
  double annualIncome = scanner.nextDouble();

  Taxpayer taxpayer = new Taxpayer(name, annualIncome);

  double taxAmount = taxpayer.calculateTax();

  System.out.printf("Taxpayer: %s\n", taxpayer.getName());
  System.out.printf("Tax to be paid: R$ %.2f\n", taxAmount);

  scanner.close();
}