package org.homework.task22;

public abstract class Vehicle {

    private String name;
    private int numberOfWheels;

    public Vehicle(String name, int numberOfWheels) {
        this.name = name;
        this.numberOfWheels = numberOfWheels;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.isEmpty()) {
            this.name = name;
        }
    }

    public int getNumberOfWheels() {
        return numberOfWheels;
    }

    public void setNumberOfWheels(int numberOfWheels) {
        if (numberOfWheels > 0) {
            this.numberOfWheels = numberOfWheels;
        }
    }

    public void print() {
        System.out.println("Название: " + name);
        System.out.println("Количество колёс : " + numberOfWheels);
    }
}
