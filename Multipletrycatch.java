public class Multipletrycatch {
    public static void main(String[] args){
        try{
            int values[]={10,20};
            System.out.println(values[1]);
            /*int result = 10/0;
            System.out.println(result);*/
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("invalid array position");

        }catch(Exception e){     //global exception
            System.out.println("some other program");
        }
    }
    
}
