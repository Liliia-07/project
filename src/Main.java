import java.util.Scanner;

class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        StepTracker stepTracker = new StepTracker(scanner);

        while (true) {
            printMenu();

            int menuItem = scanner.nextInt();

            if (menuItem == 1) {
                stepTracker.addNewNumberStepsPerDay();
            } else if (menuItem == 2) {
                stepTracker.changeStepGoal();
            } else if (menuItem == 3) {
                stepTracker.printStatistic();
            } else if (menuItem == 4) {
                return;
            } else {
                System.out.println("Некорректный ввод пункта меню!");
            }
        }
    }

    static void printMenu() {
        System.out.println("1 - Ввести количество шагов за определённый день");
        System.out.println("2 - Изменить цель по количеству шагов в день");
        System.out.println("3 - Напечатать статистику за определённый месяц");
        System.out.println("4 - Ввыйти из приложения");
    }
}