package org.homework.task24;

import java.util.ArrayList;
import java.util.List;

public class Shop {

    public List<String> items = new ArrayList<>();

    public void add(String item) {
        items.add(item);
    }

    public void removeAll(String item) {
        items.removeIf(i -> i.equals(item));
    }
}
