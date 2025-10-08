package Area;

public class calculateBMI{
    double height;
    double weight;
    
public calculateBMI(double weight, double height) {
    if (height <= 0) {
        throw new IllegalArgumentException("Height must be greater than zero.");
    }
    this.weight=weight;
    this.height=height;
}
    public double calBMI() {
        return weight / (height * height);
}

public String getBMICategory() {
    double BMI=calBMI();
    if (BMI < 18.5) {
        return "Underweight";
    } else if (BMI < 24.9) {
        return "Normal weight";
    } else if (BMI < 29.9) {
        return "Overweight";
    } else {
        return "Obesity";
    }
}
}











