import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) { // главный метод

        Scanner scanner = new Scanner(System.in); // ввод с клавиатуры
        Race race = new Race(); // объект гонка для начальных данных лидера

        for (int i = 1; i <= 3; i++) { // цикл на 3 автомобиля
            System.out.println("Введите название автомобиля №" + i + ":"); // выводим на экран сообщение
            String name = scanner.nextLine(); // вводим название автомобиля, читаем строку целиком

            while (true) {
                System.out.println("Введите скорость автомобиля №" + i + ":"); // выводим на экран сообщение
                try { // начало блока обработки ошибки
                    int speed = scanner.nextInt(); // вводим скорость автомобиля
                    scanner.nextLine(); // "съедаем" остаток строки после числа

                    if (speed >= 0 && speed <= 250) { // проверяем диапазон скорости, если в диапазоне, то
                        Automobile automobile = new Automobile(name, speed); // создаём объект
                        race.testNewLeader(automobile.getName(), automobile.getSpeed()); // проверяем данные лидера
                        break; // останавливаем цикл
                    } else { // если скорость не в диапазоне, то
                        System.out.println("Неправильная скорость"); // выводим на экран сообщение
                    }
                } catch (InputMismatchException e) { // ловит только ошибки несоответствия типа
                    System.out.println("Ошибка ввода! Введите целое число.");
                    scanner.next(); // Очищаем неверный ввод из буфера
                }
            }
        }
        System.out.println("Самая быстрая машина:" + race.leader);
    }
}