public class Positivenumbervalidator {
    static void validatePositive(int number){
        if(number<=0){
            throw new IllegalArgumentException("number must be positive. receieved: "+ number);
        }
        System.out.println("valid positive number: "+ number);
    }
    public static void main(String[] args) {
        try{
            validatePositive(25);
        }catch(IllegalArgumentException e){
            System.out.println("error: "+ e.getMessage());
        }
        try{
            validatePositive(-25);

        }catch(IllegalArgumentException e){
            System.out.println("error: "+e.getMessage());
        }
        
    }
    
}

