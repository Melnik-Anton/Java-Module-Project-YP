public class Automobile { // создаём класс автомобиль
    private String name; // переменная для названия автомобиля
    private int speed; // переменная для скорости автомобиля
    Automobile(String name, int speed) { // конструктор параметров каждого автомобиля
        this.name = name; // присвоение параметра имя
        this.speed = speed; // присвоение параметра скорость
    }
    public String getName() { // геттер для доступа к private-полю извне
        return name;
    }
    public int getSpeed() { // геттер для доступа к private-полю извне
        return speed;
    }
}