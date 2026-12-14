public class Marksvalidation extends Exception{
    public InvalidMarksException(String message){
        super(message);
    }
}
public class Marksvalidation{
    static void validateMarks(int marks) throws InvalidMarksException{
        if(marks<0 || marks>100){
            throw new InvalidMarksException("invald marks: "+ marks+ ".marks must be between 0 to 100.");
        }System.out.println("valid marks recorded: "+ marks);
    }
}