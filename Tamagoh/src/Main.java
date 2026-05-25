import java.util.Scanner;
import java.util.Timer;
import java.util.TimerTask;

public class Main {
    private static Pet pet;
    private static Scanner scanner;
    private static boolean running = true;
    private static Timer timer;

    public static void main(String[] args) {
        scanner = new Scanner(System.in);

        System.out.println("Добро пожаловать в Текстовый Тамогочи");


        pet = Pet.load();

        if (pet == null) {
            System.out.print("Дайте имя своему питомцу: ");
            String name = scanner.nextLine().trim();

            if (name.isEmpty()) {
                name = "Гриша";
            }

            pet = new Pet(name);
            System.out.println("Создан новый питомец!");
        }
        else {
            System.out.println("С возращением! Продолжай ухаживать за " + pet.getName());
        }

        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            if (pet != null && running){
                System.out.println("\n Автосохранение перед выходом...");
                pet.save();
            }
        }));

        startTimer();

        Timer timer = new Timer();
        TimerTask task = new TimerTask() {
            @Override
            public void run() {
                if (running) {
                    System.out.println("\n === Прошла 1 минута. Питомец чуть проголодался и устал... ===");
                    pet.passTime(1);
                }
            }
        };

        while (running) {
            pet.showStats();
            System.out.println("\nВыбери действие:");
            System.out.println("1. Покормить");
            System.out.println("2. Поиграть");
            System.out.println("3. Помыться");
            System.out.println("4. Поспать");
            System.out.println("5. Удалить сохранение");
            System.out.println("6. Выйти и сохранить");
            System.out.println("0. Выйти");
            System.out.print("Ваше действие: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    pet.feed();
                    break;
                case "2":
                    pet.play();
                    break;
                case "3":
                    pet.wash();
                    break;
                case "4":
                    pet.sleep();
                    break;
                case "5":
                    System.out.println("Вы уверены что хотите удалить сохранение");
                    String confirm = scanner.nextLine().trim().toLowerCase();
                    if (confirm.equals("y") || confirm.equals("yes") || confirm.equals("да")) {
                        Pet.deleteSave();
                        System.out.println("Перезапуск игры");
                        running = false;
                        stopTimer();
                        scanner.close();
                        return;
                    }
                    break;
                case "6":
                    pet.save();
                case "0":
                    System.out.println("До следующий встречи!");
                    running = false;
                    stopTimer();
                    scanner.close();
                    return;
                default:
                    System.out.println("Неверный ввод, попробуйте снова.");
            }

            if (running) {
                System.out.println("Нажмите Enter, чтобы продолжить...");
                scanner.nextLine();
            }
        }
    }

private static void startTimer() {
    Timer timer = new Timer();
    TimerTask task = new TimerTask() {
        @Override
        public void run() {
            if (running) {
                System.out.println("\n === Прошла 1 минута. Питомец чуть проголодался и устал... ===");
                pet.passTime(1);
            }
        }
    };
    timer.scheduleAtFixedRate(task, 600, 6000);
}

private static void stopTimer() {
        if (timer != null) {
            timer.cancel();
        }
}


}
