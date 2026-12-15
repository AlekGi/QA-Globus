package org.homework.task19;

import org.homework.task19.privatePackage.PrivateClassUser;
import org.homework.task19.protectedPackage.ProtectedClass;
import org.homework.task19.publicPackage.PublicClass;

public class Program {
    public static void main(String[] args) {

        PrivateClassUser privateClass = new PrivateClassUser(); // Класс инкапсулирован, на вход ничего не принимает, только через геттеры/сеттеры можно обращаться
        ProtectedClass protectedClass = new ProtectedClass();
        PublicClass publicClass = new PublicClass();

        privateClass.setName("Олег"); // Класс на вход принимает параметр Имя
        privateClass.setAge(36); // Класс на вход принимает параметр Возраст
        System.out.println(privateClass.getName() + privateClass.getAge());

        // protectedClass.protectedMethod(); // Нет доступа извне к защищенному методу
        publicClass.publicMethod(); // Есть доступ к публичному методу

    }
}
