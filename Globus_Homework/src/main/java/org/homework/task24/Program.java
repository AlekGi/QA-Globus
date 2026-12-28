package org.homework.task24;

public class Program {
    public static void main(String[] args) {

        Shop list = new Shop();
        list.add("хлеб");
        list.add("вода");
        list.add("колбаса");
        list.add("сыр");
        list.add("яйца");
        list.add("мясо");

        System.out.println(list.items); // [хлеб, вода, колбаса, сыр, яйца, мясо]

        list.removeAll("вода"); // Удаляет все вхождения заданного элемента
        list.removeAll("яйца"); // Удаляет все вхождения заданного элемента
        list.removeAll("мясо"); // Удаляет все вхождения заданного элемента

        System.out.println(list.items); // [хлеб, колбаса, сыр]
    }
}
