package org.lesson.lesson_24_12_26.collection;

import java.util.*;
import java.util.stream.Collectors;

public class CollectionsDemo {

    public static void main(String[] args) {
        demonstrateList();
        demonstrateSet();
        demonstrateMap();
//        demonstrateQueue();
//        demonstrateDeque();
//        demonstrateStreams();
    }

    // ==================== LIST ====================
    private static void demonstrateList() {
        System.out.println("=== LIST (ArrayList, LinkedList) ===");

// ArrayList — быстрый доступ по индексу
        List<String> arrayList = new ArrayList<>();
        arrayList.add("Java");
        arrayList.add("Python");
        arrayList.add("C++");
        arrayList.add(1, "Kotlin"); // вставка по индексу
        System.out.println("ArrayList: " + arrayList);

// Доступ по индексу
        System.out.println("Элемент [0]: " + arrayList.get(0));

// Удаление
        arrayList.remove("C++");
        System.out.println("После удаления C++: " + arrayList);

// Поиск
        System.out.println("Содержит Java? " + arrayList.contains("Java"));

// Размер
        System.out.println("Размер: " + arrayList.size());

// LinkedList — быстрые вставки/удаления в начале и конце
        LinkedList<Integer> linkedList = new LinkedList<>();
        linkedList.add(10);
        linkedList.addFirst(5);
        linkedList.addLast(20);
        System.out.println("LinkedList: " + linkedList);
        System.out.println("Первый: " + linkedList.getFirst() +
                ", последний: " + linkedList.getLast());
        System.out.println();
    }

    // ==================== SET ====================
    private static void demonstrateSet() {
        System.out.println("=== SET (HashSet, TreeSet, LinkedHashSet) ===");

// HashSet — неупорядоченный, уникальные элементы
        Set<String> hashSet = new HashSet<>();
        hashSet.add("A");
        hashSet.add("B");
        hashSet.add("A"); // дубликат не добавится
        System.out.println("HashSet: " + hashSet + " (размер: " + hashSet.size() + ")");

// LinkedHashSet — сохраняет порядок добавления
        Set<String> linkedHashSet = new LinkedHashSet<>();
        linkedHashSet.add("Banana");
        linkedHashSet.add("Apple");
        linkedHashSet.add("Cherry");
        System.out.println("LinkedHashSet: " + linkedHashSet);

// TreeSet — отсортирован
        Set<Integer> treeSet = new TreeSet<>(Arrays.asList(5, 1, 9, 3, 7));
        System.out.println("TreeSet (отсортирован): " + treeSet);
        System.out.println("Первый: " + ((TreeSet<Integer>) treeSet).first() +
                ", последний: " + ((TreeSet<Integer>) treeSet).last());
        System.out.println();
    }

    // ==================== MAP ====================
    private static void demonstrateMap() {
        System.out.println("=== MAP (HashMap, TreeMap) ===");

// HashMap — пары ключ-значение
        Map<String, Integer> ages = new HashMap<>();
        ages.put("Alice", 30);
        ages.put("Bob", 25);
        ages.put("Charlie", 35);

        System.out.println("HashMap: " + ages);
        System.out.println("Возраст Alice: " + ages.get("Alice"));
        System.out.println("Содержит ключ Bob? " + ages.containsKey("Bob"));

// Обновление
        ages.put("Bob", 26);
        ages.merge("Alice", 1, Integer::sum); // увеличиваем на 1

// Перебор
        for (Map.Entry<String, Integer> entry : ages.entrySet()) {
            System.out.println(" " + entry.getKey() + " -> " + entry.getValue());
        }

// Поиск
        System.out.println("До 30 лет: " + ages.entrySet().stream()
                .filter(e -> e.getValue() < 30)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList()));

// TreeMap — сортирует по ключу
        Map<String, Integer> treeMap = new TreeMap<>(ages);
        System.out.println("TreeMap (отсортирован по ключу): " + treeMap);
        System.out.println();
    }

// ==================== QUEUE ====================
//    private static void
}