
package Area;
import java.util.Scanner;

public class Weight {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            
            System.out.print("Enter your weight: ");
            double weight = scanner.nextDouble();
            System.out.println("You entered: " + weight);

            System.out.print("Enter your height: ");
            double height = scanner.nextDouble();
            System.out.println("You entered: " + height);

            
            calculateBMI bmiCalculator = new calculateBMI(weight, height);

            
            double BMI = bmiCalculator.calBMI();
            
            System.out.printf("Your BMI is: %.2f%n", BMI);
            System.out.println("BMI Category: " + bmiCalculator.getBMICategory());
        }
    }
}
