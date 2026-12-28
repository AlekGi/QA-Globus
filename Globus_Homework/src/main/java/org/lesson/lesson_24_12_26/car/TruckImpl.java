package org.lesson.lesson_24_12_26.car;

public class TruckImpl implements Car{
    @Override
    public void drive() {
        System.out.println("Грузовик едет");
    }
    @Override
    public void stop() {
        System.out.println("Грузовик остановился");
    }
}
