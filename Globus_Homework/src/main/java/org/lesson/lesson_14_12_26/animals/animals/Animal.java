package org.lesson.lesson_14_12_26.animals.animals;

public class Animal{
    protected String name;

    public Animal(String name){
        this.name = name;
    }

    public void info(){
        System.out.println("Животное: " + name);
    }
}
