package CollectionFramework.List;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AllMethodArraylist {
    public static void main(String[] args) {
                // 1. Create an ArrayList
        List<Integer> list = new ArrayList<>();

        // 2. add() - Add elements
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(20);
        System.out.println("Original List: " + list);

        // 3. add(index, element) - Insert at a position
        list.add(1, 15);
        System.out.println("After add(index): " + list);

        // 4. get(index) - Access an element
        System.out.println("Element at index 2: " + list.get(2));

        // 5. set(index, element) - Update an element
        list.set(0, 100);
        System.out.println("After set(): " + list);

        // 6. size() - Count elements
        System.out.println("Size: " + list.size());

        // 7. contains() - Check an element
        System.out.println("Contains 30? " + list.contains(30));

        // 8. indexOf() - First occurrence
        System.out.println("First index of 20: " + list.indexOf(20));

        // 9. lastIndexOf() - Last occurrence
        System.out.println("Last index of 20: " + list.lastIndexOf(20));

        // 10. isEmpty() - Check whether empty
        System.out.println("Is empty? " + list.isEmpty());

        // 11. remove(index) - Remove by index
        list.remove(0);
        System.out.println("After remove(index): " + list);

        // 12. remove(Object) - Remove by value
        list.remove(Integer.valueOf(20));
        System.out.println("After remove(value): " + list);

        // 13. addAll() - Add another collection
        List<Integer> extra = new ArrayList<>();
        extra.add(50);
        extra.add(60);
        list.addAll(extra);
        System.out.println("After addAll(): " + list);

        // 14. containsAll() - Check all elements
        System.out.println("Contains all extra? " +
                list.containsAll(extra));

        // 15. removeAll() - Remove matching elements
        list.removeAll(extra);
        System.out.println("After removeAll(): " + list);

        // 16. Add elements again for more examples
        list.add(50);
        list.add(60);
        list.add(70);

        // 17. sort() - Sort in ascending order
        list.sort(null);
        System.out.println("Ascending order: " + list);

        // 18. Collections.reverse() - Reverse order
        Collections.reverse(list);
        System.out.println("Reversed list: " + list);

        // 19. Collections.max() - Maximum element
        System.out.println("Maximum: " + Collections.max(list));

        // 20. Collections.min() - Minimum element
        System.out.println("Minimum: " + Collections.min(list));

        // 21. for loop - Traverse using index
        System.out.print("For loop: ");
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i) + " ");
        }
        System.out.println();

        // 22. Enhanced for loop
        System.out.print("Enhanced for loop: ");
        for (int num : list) {
            System.out.print(num + " ");
        }
        System.out.println();

        // 23. forEach() - Traverse using lambda
        System.out.print("forEach: ");
        list.forEach(num -> System.out.print(num + " "));
        System.out.println();

        // 24. subList() - Get a portion of the list
        System.out.println("subList(0, 2): " +
                list.subList(0, 2));

        // 25. toArray() - Convert to an array
        Integer[] arr = list.toArray(new Integer[0]);
        System.out.println("Array length: " + arr.length);

        // 26. retainAll() - Keep only matching elements
        List<Integer> keep = new ArrayList<>();
        keep.add(50);
        keep.add(70);
        list.retainAll(keep);
        System.out.println("After retainAll(): " + list);

        // 27. clear() - Remove all elements
        list.clear();
        System.out.println("After clear(): " + list);

        // 28. isEmpty() again
        System.out.println("Is empty now? " + list.isEmpty());
    }
}
