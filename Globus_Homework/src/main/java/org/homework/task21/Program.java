package org.homework.task21;

public class Program {
    public static void main(String[] args) {

        String name1 = "Автомобиль 1";
        String name2 = "Грузовик 1";
        int carWheels = 4;
        int truckWheels = 6;
        String body = "Хетчбек";
        int carryCapacity = 10;

        Car car = new Car(name1, carWheels, body);
        Truck truck = new Truck(name2, truckWheels, carryCapacity);

        car.print();
        car.drive(); // Метод из интерфейса
        car.stop(); // Метод из интерфейса
        truck.print();
        truck.drive(); // Метод из интерфейса
        truck.stop(); // Метод из интерфейса
    }
}
