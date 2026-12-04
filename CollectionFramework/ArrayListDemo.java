package CollectionFramework;

import java.util.*;

public class ArrayListDemo {
    public static void main(String[] args) {
        List<Integer> marks = new ArrayList<>();
        marks.add(23);
        marks.add(34);
        marks.add(34);
        System.out.println(marks);

        marks.set(1, 90);
        marks.remove(0);
        System.out.println(marks);
    }
}
