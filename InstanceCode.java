class demo{
    static{
        System.out.println("1. staticblock");}{
            System.out.println("2. instance block");}
            demo(){
                System.out.println("3. constructor");
            }
            public static void main(String[] args) {
                System.out.println("main starts ");
                new demo();}
            }

        
    
    
