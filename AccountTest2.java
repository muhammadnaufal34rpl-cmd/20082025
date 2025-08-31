public class AccountTest2 {


    public static void main(String[] args) {
    SavingsAccount a = new SavingsAccount();
    a.setName("Hafizh");           
    a.deposit(10000);            
    double interest = a.calcInterest(); 
    a.deposit(interest);          
    System.out.println("Final balance for " + a.getName() + ": " + a.getBalance());
}
}

   
