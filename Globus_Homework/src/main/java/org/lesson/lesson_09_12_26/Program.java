package org.lesson.lesson_09_12_26;

import java.util.ArrayList;
import java.util.List;

public class Program {
    public static void main(String[] args) {

        List<String> colours = new ArrayList<>();
        colours.add("red");
        colours.add("green");
        colours.add("blue");


        Lamborgini car = new Lamborgini("Ламборджини", colours.get(0), 2015, "Диабло", 330, 25000);

        System.out.println(car);
    }


}
