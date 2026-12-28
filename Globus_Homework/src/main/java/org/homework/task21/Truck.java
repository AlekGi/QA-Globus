package org.homework.task21;

public class Truck extends Vehicle implements  VehicleInterface {

    private int carryCapacity;

    public Truck(String name, int numberOfWheels, int carryCapacity) {
        super(name, numberOfWheels);
        this.carryCapacity = carryCapacity;
    }

    public int getCarryCapacity() {
        return carryCapacity;
    }

    public void setCarryCapacity(int carryCapacity) {
        if (carryCapacity > 4) {
            this.carryCapacity = carryCapacity;
        }
    }

    public void setNumberOfWheels(int numberOfWheels) {
        if (numberOfWheels >= 4) {
            super.setNumberOfWheels(numberOfWheels);
        }
    }

    public void print(){
        super.print();
        System.out.println("Грузоподъемность: " + carryCapacity);
    }

    @Override
    public void drive() {
        System.out.println("Грузовик едет");
    }

    @Override
    public void stop() {
        System.out.println("Грузовик остановился");
    }
}
