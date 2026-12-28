package org.homework.task25.task1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

public class Program {
    public static void main(String[] args) {

        Random rand = new Random();
        List<Integer> list = new ArrayList<>();

        // Делаем рандомный список
        for (int i = 0; i <= 10; i++) {
            int num = rand.nextInt(100);
            list.add(num);
        }
        System.out.println(list); // Созданный список

        // Создаем итератор
        Iterator<Integer> itr = list.iterator();
        while (itr.hasNext()) {
            Integer num = itr.next();
            if (num % 2 == 0) {
                itr.remove();
            }
        }
        System.out.println(list); // Удаление чётных чисел
    }
}
