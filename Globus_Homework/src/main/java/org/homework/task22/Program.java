package org.homework.task22;

import java.util.ArrayList;
import java.util.List;

public class Program {
    public static void main(String[] args) {


        List<String> cars = new ArrayList<>(); // Использование дженериков
        cars.add(Cars.TOYOTA.name()); // Использование enum
        cars.add(Cars.BMW.name());
        cars.add(Cars.SEAT.name());
        cars.add(Cars.FORD.name());


        int carWheels = 4;
        int truckWheels = 6;
        String body = "Хетчбек";
        int carryCapacity = 10;

        Car car = new Car(cars.get(1), carWheels, body);
        Truck truck = new Truck(cars.get(3), truckWheels, carryCapacity);

        car.print();
        car.drive(); // Метод из интерфейса
        car.stop(); // Метод из интерфейса
        System.out.println("------------------------------");
        truck.print();
        truck.drive(); // Метод из интерфейса
        truck.stop(); // Метод из интерфейса
    }
}
