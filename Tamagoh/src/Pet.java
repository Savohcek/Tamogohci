import java.io.*;
import java.time.LocalDateTime;
import java.time.Duration;

public class Pet {

    private String name;
    private int happy;
    private int purity;
    private int energy;
    private int hungre;
    private LocalDateTime lastSaveTime;

    public Pet (String name) {
        this.name = name;
        happy = 50;
        purity = 50;
        energy = 50;
        hungre = 50;
        this.lastSaveTime = LocalDateTime.now();
    }

    private Pet(String name, int hungre, int energy, int happy, int purity, LocalDateTime lastSaveTime) {
        this.name = name;
        this.happy = happy;
        this.purity = purity;
        this.energy = energy;
        this.hungre = hungre;
        this.lastSaveTime = lastSaveTime;
    }

    public void  applyMissedTime() {
        if (lastSaveTime == null) {
            return;
        }
        LocalDateTime now = LocalDateTime.now();
        Duration duration = Duration.between(lastSaveTime, now);
        long minutesPassed = duration.toMinutes();

        if (minutesPassed <= 0) {
            return;
        }

        int hoursMissed = (int)(minutesPassed / 6);
        
        if (hoursMissed > 0) {
            System.out.println("\n Вас не было " + minutesPassed + "минут.");

            hungre += 5 * hoursMissed;
            energy -= 3 * hoursMissed;
            happy -= 2 * hoursMissed;
            purity -= 4 * hoursMissed;

            hungre += (int)(Math.random() * 5) - 2;
            energy += (int)(Math.random() * 3) - 1;

            checkBounds();

            System.out.println("Голод возрос на " + (5 * hoursMissed));
            System.out.println("Энергия упала на " + (3 * hoursMissed));
            System.out.println("Счастье упало на " + (2 * hoursMissed));
            System.out.println("Чистота упала на " + (4 * hoursMissed));

            checkAlive();

            lastSaveTime = now;
        }
    }

    private int clamp(int value) {
        return Math.max(0, Math.min(100, value));
    }

    private void checkBounds() {
        this.happy = clamp(this.happy);
        this.purity = clamp(this.purity);
        this.energy = clamp(this.energy);
        this.hungre = clamp(this.hungre);
    }

    private void checkAlive() {
        if (happy <= 0) {
            System.out.println("\n " + name + " умер из-за потому, что ты его не гладил... Ты проиграл.");
            deleteSave();
            System.exit(0);
        }
        if (purity <= 0) {
            System.out.println("\n " + name + " умер потому, что увлёкся хойкой... Ты проиграл.");
            deleteSave();
            System.exit(0);
        }
        if (energy <= 0) {
            System.out.println("\n " + name + " умер потому, что устал... Ты проиграл.");
            deleteSave();
            System.exit(0);
        }
        if (hungre >= 100) {
            System.out.println("\n " + name + " он не умер, он стал веганом... Ты проиграл.");
            deleteSave();
            System.exit(0);
        }
    }

    public void feed() {
        if (hungre >= 80) {
            System.out.println(name + " очень сильно проголодался и очень вкусненько поел");
        } else {
            System.out.println(name + " покушал");
        }
        hungre -= 25;
        happy += 5;
        energy += 10;
        purity -= 10;
        checkBounds();
    }

    public void play() {
        if (energy < 20) {
            System.out.println(name + " слишком устал для игр. Для начала дайте ему отдохнуть");
            return;
        }
        if (purity < 30) {
            System.out.println(name + " испачкался с начало нужно помыться чтобы поиграть");
            return;
        }

        System.out.println("Вы играите с " + name);
        happy += 20;
        energy -= 25;
        hungre += 15;
        purity -= 10;
        checkBounds();
    }

    public void sleep() {
        System.out.println(name + " спит...");
        energy += 40;
        hungre += 10;
        happy += 5;
        checkBounds();
    }

    public void wash() {
        if (purity >= 80) {
            System.out.println(name + " итак слишком чистенький");
        } else {
            System.out.println("Вы моете " + name + ". Он поёт в душе");
        }
        purity += 30;
        happy += 10;
        energy -= 5;
        checkBounds();
    }

    public void passTime(int hours) {
        if (hours <= 0) return;

        System.out.println("\n=== Прошло времени " + hours + " минут ===");
        hungre += 5 * hours;
        energy -= 3 * hours;
        happy -= 2 * hours;
        purity -= 4 * hours;

        checkBounds();
        checkAlive();

        hungre += (int) (Math.random() * 5) - 2;
        energy += (int) (Math.random() * 3) - 1;

        showStats();
        System.out.println("\nВыбери действие:");
        System.out.println("1. Покормить");
        System.out.println("2. Поиграть");
        System.out.println("3. Помыться");
        System.out.println("4. Поспать");
        System.out.println("5. Удалить сохранение");
        System.out.println("6. Выйти и сохранить");
        System.out.println("0. Выйти");
        System.out.print("Ваше действие: ");
    }

    public void passTime() {
        passTime(1);
    }

    public void showStats() {


        System.out.println("Голод:     " + hungre + "/100");
        if (hungre < 30) {
            System.out.println("Сытый");
        } else {
            if (hungre < 70) {
                System.out.println("Базовый минимум");
            } else {
                System.out.println("ОЧЕНЬ ХОЧЕТ КУШКАТЬ");
            }
        }

        System.out.println("Счастье:     " + happy + "/100");
        if (happy > 70) {
            System.out.println("Сидит и лыбу давит");
        } else {
            if (happy > 30) {
                System.out.println("Вполне доволен");
            } else {
                System.out.println("Пустил слезинку");
            }
        }

        System.out.println("Чистота:     " + purity + "/100");
        if (purity > 70) {
            System.out.println("Блестит как бриллиант");
        } else {
            if (purity > 30) {
                System.out.println("Стоит сходить в душ");
            } else {
                System.out.println("ФИЗМАТ");
            }
        }

        System.out.println("Энергия:     " + energy + "/100");
        if (energy > 70) {
            System.out.println("Полон сил");
        } else {
            if (energy > 30) {
                System.out.println("Сходил на половину пар");
            } else {
                System.out.println("Сходил на все 5 пар");
            }
        }

        System.out.println("=" .repeat(25));
    }

    private void updateSaveTime() {
        this.lastSaveTime = LocalDateTime.now();
    }

    public void save() {
        updateSaveTime();
        try (PrintWriter writer = new PrintWriter(new PrintWriter("save.txt"))) {
            writer.println(name);
            writer.println(hungre);
            writer.println(energy);
            writer.println(happy);
            writer.println(purity);
            writer.println(lastSaveTime.toString());
            System.out.println("Игра сохранена!");
        }
        catch (IOException e) {
            System.out.println("Ошибка сохранения: " + e.getMessage());
        }
    }

    public static Pet load() {
        File saveFile = new File("save.txt");
        if (!saveFile.exists()) {
            return null;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(saveFile))) {
            String name = reader.readLine();
            if (name == null) return null;

            int hungre = Integer.parseInt(reader.readLine());
            int energy = Integer.parseInt(reader.readLine());
            int happy = Integer.parseInt(reader.readLine());
            int purity = Integer.parseInt(reader.readLine());

            String timerStr = reader.readLine();
            LocalDateTime saveTime = LocalDateTime.now();
            if (timerStr != null && !timerStr.isEmpty()) {
                saveTime = LocalDateTime.parse(timerStr);
            }
            System.out.println("Сохранение загружено");
            System.out.println("Последние время захода: " + saveTime);

            Pet pet = new Pet(name, hungre, energy, happy, purity, saveTime);

            pet.applyMissedTime();

            return pet;
        }
        catch (IOException | NumberFormatException e) {
            System.out.println("Ошибка при загрузке: " + e.getMessage());
            return null;
        }
    }

    public static void deleteSave() {
        File saveFile = new File("save.txt");
        if (saveFile.exists()) {
            saveFile.delete();
            System.out.println("Файл сохранён");
        }
    }

    public String getName() {
        return name;
    }
}
