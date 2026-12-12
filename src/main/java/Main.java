import java.util.Scanner;
import java.util.InputMismatchException;


public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Необходимо создать 3 автомобиля, с параметрами: название и скорость");

        String name1 = Tasks.readName(scanner, 1);
        int speed1 = Tasks.readSpeed(scanner, 1);
        Car car1 = new Car(name1, speed1);

        String name2 = Tasks.readName(scanner, 2);
        int speed2 = Tasks.readSpeed(scanner, 2);
        Car car2= new Car(name2, speed2);

        String name3 = Tasks.readName(scanner, 3);
        int speed3 = Tasks.readSpeed(scanner, 3);
        Car car3= new Car(name3, speed3);

        // Эта часть мне для диагностики (логирования)!
        System.out.printf("Итоги: %s - скорость %d км/ч, %s - скорость %d км/ч, %s - скорость %d км/ч%n",
                car1.getName(), car1.getSpeed(),
                car2.getName(), car2.getSpeed(),
                car3.getName(), car3.getSpeed());

        Race race = new Race(car1, car2, car3);

        Car lider = race.findLider();

        System.out.println("Самая быстрая машина: " + lider);

        scanner.close();
    }
}

class Car {
    String name;
    int speed;

    public Car(String name, int speed) {
        this.name = name;
        this.speed = speed;
    }

    public String getName() {
        return name;
    }
    public int getSpeed() {
        return speed;
    }

    public  int getDistance() {
        return 24*speed;
    }
    @Override
    public String toString() {
        return name;
    }
}

class Race {
    Car car1;
    Car car2;
    Car car3;

    public Race(Car car1, Car car2, Car car3) {
        this.car1 = car1;
        this.car2 = car2;
        this.car3 = car3;
    }
    public Car findLider() {
        Car lider = car1;
        if (car2.getDistance() > lider.getDistance()) {
            lider = car2;
        }
        if (car3.getDistance() > lider.getDistance()) {
            lider = car3;
        }
        return lider;
    }
}
class Tasks {

    public static String readName(Scanner scanner, int number) {
        while (true) {
            System.out.println("— Введите название машины №" + number + ": ");
            String name = scanner.nextLine().trim();
            if (!name.isEmpty()) return name;
            System.out.println("Ошибка: название не может быть пустым. Повторите ввод.");
        }
    }

    public static int readSpeed(Scanner scanner, int number) {
        while (true) {
            System.out.println("— Введите скорость машины №" + number + " (0–250): ");
            try {
                int speed = scanner.nextInt();
                scanner.nextLine();
                if (speed >= 0 && speed <= 250) return speed;
                System.out.println("Ошибка: скорость должна быть от 0 до 250 км/ч. Повторите ввод.");
            } catch (InputMismatchException e) {
                System.out.println("Ошибка: нужно ввести целое число. Повторите ввод.");
                scanner.nextLine();
            }
        }
    }
}