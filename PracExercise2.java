import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public class PracExercise2{
    public static void main(String[] args) {
        List<Integer> rolls = new ArrayList<>();
        rolls.add(-5);
        rolls.add(42);

        Iterator<Integer> rollnum = rolls.iterator();    // #
        while(rollnum.hasNext()) {
            int roll = rollnum.next();
            if (roll>0) {
                System.out.println("valid rollnumber: "+roll);
                break;       //#
            }
            System.out.println("invalid rollnumber: "+roll);
        }
        List<Double> marksList = new ArrayList<>(); 
        marksList.add(56.0);
        marksList.add(142.23);
        marksList.add(45.98);
        Iterator<Double> marksIt = marksList.iterator();
        while (marksIt.hasNext()){
            double marks = marksIt.next();
            if(marks>0 && marks<=100){
                System.out.println("valid marks: "+ marks);
                break;
            }
            System.out.println("invalid marks: "+ marks);
        }   
    }
}
