package org.homework.task20;

public class Truck extends Vehicle {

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

}
