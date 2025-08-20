public class AccountTest {
    public static void main(String[] args) {
        System.out.println("======Tabungan Nasabah1======");
        SavingsAccount sa0001 = new SavingsAccount();
        sa0001.name = "Jasmine";
        sa0001.balance = 20000;
        sa0001.deposit(10000);
        sa0001.interestRate = 0.02;
        sa0001.displayCustomer(0);
        
        

        sa0001.withdraw(3000);
        sa0001.deposit( 2000);
        sa0001.calcInterest();

        System.out.println("=====Tabungan Nasabah2======");
        SavingsAccount sa0002 = new SavingsAccount();
        sa0002.name = "Reynatha";
        sa0002.balance = 30000;
        sa0002.deposit(20000);
        sa0002.interestRate = 0.03;
        sa0002.displayCustomer(0);
        
        sa0002.withdraw(5000);
        sa0002.deposit(2000);
        sa0002.calcInterest();
    
        
    }
}