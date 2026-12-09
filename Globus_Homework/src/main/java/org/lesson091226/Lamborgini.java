package org.lesson;

public class Lamborgini extends AllCars{

    public Lamborgini(String name, String color, int year, String model, int speed) {
        super(name, color, year, model, speed);
    }

    @Override
    public String toString() {
        return "Название - " + name + "\nЦвет - " + color + "\nГод - " + year + "\nМодель - " + model + "\nСкорость - " + speed;
    }
}
