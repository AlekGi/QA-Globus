package org.lesson.lesson_09_12_26;

public abstract class Car {

    String name;
    String color;
    int year;
    String model;
    int speed;

    public Car(String name, String color, int year, String model, int speed) {
        this.name = name;
        this.color = color;
        this.year = year;
        this.model = model;
        this.speed = speed;
    }

    public String getName() {
        return name;
    }

    public String getColor() {
        return color;
    }

    public int getYear() {
        return year;
    }

    public String getModel() {
        return model;
    }

    public int getSpeed() {
        return speed;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }
}
