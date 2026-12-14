import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public class IteratorCode{
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
names.add("asha");
names.add("rahul");
names.add("abhi");
names.add("megha");
Iterator<String> iterator = names.iterator();
while(iterator.hasNext()){
    String name= iterator.next();
    System.out.println(name);
}        
    }
}

