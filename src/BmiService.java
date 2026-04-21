public class BmiService {

    public int calculate(double weightKg, double heightMeters) {
        // Расчет BMI: вес / (рост * рост)
        double bmi = weightKg / (heightMeters * heightMeters);

        // Превращаем дробное число в целое
        return (int) bmi;
    }
}