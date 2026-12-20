package org.lesson.lesson_09_12_26;

public class Lamborgini extends Car {

    int price;

    public Lamborgini(String name, String color, int year, String model, int speed,  int price) {
        super(name, color, year, model, speed);
        this.price = price;
    }

    @Override
    public String toString() {
        return "Название - " + name + "\nЦвет - " + color + "\nГод - " + year + "\nМодель - " + model + "\nСкорость - " + speed;
    }
}
