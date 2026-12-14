class InvalidAgeException extends Exception{
    InvalidAgeException(String message){
        super(message);
    }
}
public class CustomexcepAge{
    static void verify(int age) 
    throws InvalidAgeException{
        if(age <18){
            throw new InvalidAgeException("minimum age is 18");
        }
    System.out.println("eligible.");
        
}
public static void main(String[] args) {
    try{
        verify(16);
    }
    catch(InvalidAgeException e) {
        System.out.println(e.getMessage());
    }
}
}
