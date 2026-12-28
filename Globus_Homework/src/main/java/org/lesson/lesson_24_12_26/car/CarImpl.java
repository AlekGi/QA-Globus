package org.lesson.lesson_24_12_26.car;

public class CarImpl implements Car{
    @Override
    public void drive() {
        System.out.println("Машина едет");
    }
    @Override
    public void stop() {
        System.out.println("Машина остановилась");
    }
}
