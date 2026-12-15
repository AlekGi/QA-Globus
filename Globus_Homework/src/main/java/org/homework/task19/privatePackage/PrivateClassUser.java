package org.homework.task19.privatePackage;

public class PrivateClassUser {

    private String name;
    private int age;

    public PrivateClassUser() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.isEmpty()) {
            this.name = name;
        }
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if  (age >= 0 && age <= 150) {
            this.age = age;
        }
    }

    @Override
    public String toString() {
        return "Имя: " + name + "\n Возраст: " +  age + "\n";
    }
}
