public class SavingsAccount {
public double balance;
public double interestRate = 0.02;
public String name;

public void displayCustomer(int x){
    balance += x;
    System.out.println("Customer : " + name);
    System.out.println("Deposit : " + x);
System.out.println("Saldo Rekening Sekarang : " + balance);
}

public void deposit (int x) {
    if (x <=0) {
        System.out.println("peringatan: jumlah setoran harus positif.");
        return;
    }  
    balance += x;
System.out.println("Setor : "+x+"  |  "+"Saldo Sekarang : "+balance);

}

public void withdraw(double y ) {
    if (y < 0) {
        System.out.println("Peringatan : jumlah penarikan harus positif");
        return;
    }
    if (y > balance) {
System.out.println("Peringatan : saldo terlalu rendah");
return;
    }
    balance -= y;
    System.out.println("tarik : "+y+"  |  "+"Saldo sekarang : "+balance);
    
}
    public double calcInterest() {
        double interest = balance * interestRate / 12;
        balance += interest;
        return interest;
        
    }

}