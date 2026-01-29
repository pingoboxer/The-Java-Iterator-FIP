import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<>();

        list.add("Apple");
        list.add("Banana");
        list.add("Cherries");
        list.add("Dates");
        list.add("Guava");
        list.add("Mango");
        list.add("Orange");

        System.out.println("Before: " + list);

        Iterator<String> iterator = list.iterator();

        while (iterator.hasNext()) {

            String word = iterator.next();

            if (word.equalsIgnoreCase("guava")) {
                iterator.remove();
            }
        }

        System.out.println("After: " + list);

        Map<String, Integer> students = new HashMap<>();
        students.put("Jane", 12);
        students.put("Zion", 15);
        students.put("Rose", 11);
        students.put("Kandy", 16);
        students.put("Charles", 13);

        System.out.println("Before: " + students);

        Iterator<Map.Entry<String, Integer>> it = students.entrySet().iterator();

        while (it.hasNext()) {
            Map.Entry<String, Integer> entry = it.next();

            Integer newAge = entry.getValue() + 5 ;
            entry.setValue(newAge);
        }

        System.out.println("In the next 5 years: " + students);
    }
}