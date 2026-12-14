import java.util.HashMap;
import java.util.Map;

public class KeyMapCode{
    public static void main(String[] args) {
        Map<Integer, String> students = new HashMap<>();

        students.put(101, "asha");
        students.put(102, "rohan");
        students.put(103, "megha");
        students.put(102, "abhi");    //replaces rohan
        System.out.println(students.get(101));
        System.out.println(students.containsKey(103));
        System.out.println(students.size());

        for (Map.Entry<Integer, String> entry: students.entrySet()) {
            System.out.println(entry.getKey() +"-> "+ entry.getValue());
        }

    }
}
