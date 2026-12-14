public class Customizedexception {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        try{
            account.withdraw(2000);
            account.withdraw(4000);

        }catch(InsufficientBalanceException e){
            System.err.println("transaction failed: "+ e.getMessage());
        }catch(IllegalArgumentException e){
            System.out.println("invalid input: "+e.getMessage());
        }
        
        
    }
}
class InsufficientBalanceException extends Exception{
    public InsufficientBalanceException(String message){
        super(message);
    }
}
class BankAccount{
    private double balance = 5000;
    public void withdraw(double amount)
    throws InsufficientBalanceException {
        if(amount<=0) {
            throw new IllegalArgumentException("amount greater than zero");
        }
        if(amount>balance){
            throw new InsufficientBalanceException("insifficient balance. available: "+balance);
        }
    balance-=amount;
    System.out.println("Withdrawl successful. balance: "+balance);
}}