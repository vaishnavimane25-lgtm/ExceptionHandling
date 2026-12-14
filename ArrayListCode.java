import java.util.ArrayList;
import java.util.List;

public class ArrayListCode{
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("asha");
        names.add("rohan");
        names.add("shanaya");
        names.add("asha"); //duplicates allowed
        System.out.println(names);
        System.err.println("first: "+ names.get(0));
        System.out.println("size: "+ names.size());
        names.set(1, "rohan");
        names.remove("shayana");
        System.out.println(names);
        System.out.println("has asha? " +names.contains("asha"));

    }
}

