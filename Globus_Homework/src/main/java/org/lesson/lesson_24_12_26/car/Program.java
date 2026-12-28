package org.lesson.lesson_24_12_26.car;

public class Program {
    public static void main(String[] args) {

        CarImpl car = new CarImpl();
        TruckImpl truck = new TruckImpl();

        car.drive();
        truck.drive();
        System.out.println("---------------------");
        car.stop();
        truck.stop();
    }
}
