package org.homework.task19;

import org.homework.task19.privatePackage.PrivateClass;
import org.homework.task19.protectedPackage.ProtectedClass;
import org.homework.task19.publicPackage.PublicClass;

public class Program {
    public static void main(String[] args) {

        PrivateClass privateClass = new PrivateClass();
        ProtectedClass protectedClass = new ProtectedClass();
        PublicClass publicClass = new PublicClass();

        // privateClass.privateMethod(); // Нет доступа извне к приватному методу
        // protectedClass.protectedMethod(); // Нет доступа извне к защищенному методу
        publicClass.publicMethod(); // Есть доступ к публичному методу

    }
}
