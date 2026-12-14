public class StringtoIntegerConversion {
    public static void main(String[] args) {
        String validInput = "123";
        String invalidInput = "abc";
        try{
            int number = Integer.parseInt(validInput);
            System.out.println("converted integer: "+ number);

        }catch(NumberFormatException e){
            System.out.println("invalid numeric input: "+ validInput);
        }
        try{
            int number = Integer.parseInt(invalidInput);
            System.out.println("converted integer: "+ number);
        }catch(NumberFormatException e){
            System.out.println("invalid numeric input: "+invalidInput);
        }


        
    }
}
