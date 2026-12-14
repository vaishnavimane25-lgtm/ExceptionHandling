public class Finallycode {
    public static void main(String[] args) {
        try{
            System.out.println("Opening Operation");
            int ans = 10/2;
            System.out.println(ans);
        }catch(ArithmeticException e){
            System.out.println("calculation failed");
        }finally{
            System.out.println("cleanup step");
        }
    }
    
}
