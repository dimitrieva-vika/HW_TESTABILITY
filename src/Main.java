public class Main {
    public static void main(String[] args) {
        // Создаем объект сервиса
        BmiService service = new BmiService();

        // Данные: рост 1.87 м, вес 98 кг
        double height = 1.87;
        double weight = 98;

        // Вызываем метод calculate
        int bmi = service.calculate(weight, height);

        // Печатаем результат
        System.out.println("Индекс массы тела: " + bmi);
    }
}