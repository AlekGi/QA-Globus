package org.lesson.lesson_14_12_26.animals.dogs;

import org.lesson.lesson_14_12_26.animals.animals.Animal;

public class Dog extends Animal{

    private String breed;

    public Dog(String name, String breed) {
        super(name);
        this.breed = breed;
    }

    public void info(){
        super.info();
        System.out.println("Порода: " + breed);
    }
}
