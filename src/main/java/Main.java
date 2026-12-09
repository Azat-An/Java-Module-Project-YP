import java.util.Scanner;
import java.util.InputMismatchException;


public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Необходимо создать 3 автомобиля, с параметрами: название и скорость");

        String oneNameAvto   = readName(scanner, 1);
        int oneSpeedAvto = readSpeed(scanner, 1);

        String twoNameAvto   = readName(scanner, 2);
        int twoSpeedAvto = readSpeed(scanner, 2);

        String threeNameAvto   = readName(scanner, 3);
        int threeSpeedAvto = readSpeed(scanner, 3);


        System.out.println(String.format("Итоги: %s - скорость %d км/ч, %s - скорость %d км/ч, %s - скорость %d км/ч",oneNameAvto,oneSpeedAvto, twoNameAvto,twoSpeedAvto,threeNameAvto,threeSpeedAvto));

        String lider = autoLider(oneNameAvto, oneSpeedAvto,
                twoNameAvto, twoSpeedAvto,
                threeNameAvto, threeSpeedAvto);

        System.out.println("Самая быстрая машина: " + lider);

        scanner.close();
    }

    static String readName(Scanner scanner, int number) {
        while (true) {
            System.out.println("— Введите название машины №" + number + ": ");
            String name = scanner.nextLine().trim();
            if (!name.isEmpty()) return name;
            System.out.println("Ошибка: название не может быть пустым. Повторите ввод.");
        }
    }

    static int readSpeed(Scanner scanner, int number) {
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

    static String autoLider(String name1, int speed1,
                            String name2, int speed2,
                            String name3, int speed3) {
        String lider = name1;
        int maxSpeed = speed1;

        if (speed2 > maxSpeed) {
            maxSpeed = speed2;
            lider = name2;
        }
        if (speed3 > maxSpeed) {
            maxSpeed = speed3;
            lider = name3;
        }
        return lider;
    }
}