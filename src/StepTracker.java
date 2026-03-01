import java.util.Scanner;

class StepTracker {
    Scanner scanner;
    MonthData[] monthToData = new MonthData[12];
    int goalByStepsPerDay = 10000;
    Converter converter = new Converter();

    StepTracker(Scanner scan) {
        scanner = scan;

        for (int i = 0; i < monthToData.length; i++) {
            monthToData[i] = new MonthData();
        }
    }

    void changeStepGoal(){
        System.out.println("Введите новое количество шагов");

        int steps = scanner.nextInt();

        if (steps <= 0) {
            System.out.println("Число шагов должно быть положительным и больше 0!");
            return;
        }

        goalByStepsPerDay = steps;
    }

    void addNewNumberStepsPerDay() {
        System.out.println("Введите номер месяца");
        int month = scanner.nextInt();

        if (month < 1 || month > 12) {
            System.out.println("Неверно введен номер месяца!");
            return;
        }

        System.out.println("Введите день от 1 до 30 (включительно)");
        int day = scanner.nextInt();

        if (day < 1 || day > 30) {
            System.out.println("Неверно введен день!");
            return;
        }

        System.out.println("Введите количество шагов");
        int steps = scanner.nextInt();

        if (steps < 0) {
            System.out.println("Число шагов должно быть положительным!");
            return;
        }

        MonthData monthData = monthToData[month - 1];

        monthData.days[day - 1] = steps;
    }

    void printStatistic() {
        System.out.println("Введите число месяца");
        int month = scanner.nextInt();

        if (month < 1 || month > 12) {
            System.out.println("Неверно введен номер месяца!");
            return;
        }

        MonthData monthData = monthToData[month - 1];
        int sumSteps = monthData.sumStepsFromMonth();

        System.out.println("Количество пройденных шагов по дням: ");
        monthData.printDaysAndStepsFromMonth();

        System.out.println("Общее количество шагов за месяц: "+ sumSteps);

        System.out.println("Максимальное пройденное количество шагов в месяце: "+ monthData.maxSteps());

        System.out.println("Среднее количество шагов: "+ sumSteps/30);

        System.out.println("Пройденная дистанция (в километрах): "+ converter.convertToKm(sumSteps));

        System.out.println("Количество сожжённых килокалорий: "+ converter.convertStepsToKilocalories(sumSteps));

        System.out.println("Лучшая серия: "+ monthData.bestSeries(goalByStepsPerDay));
    }
}
