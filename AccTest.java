public class AccTest {
    public static void main(String[] args) {
        System.out.println("======Tabungan Saya======");
        savingsaccount sa0001 = new savingsaccount();
        sa0001.name = "Jasmine";
        sa0001.balance = 20000;
        sa0001.deposit(10000);
        sa0001.interestRate = 0.02;
        sa0001.displayCustomer(0);

        sa0001.withdraw(3000);
        sa0001.deposit(2000);
        sa0001.calcInterest();

        System.out.println("=====Tabungan Anda======");
        savingsaccount sa0002 = new savingsaccount();
        sa0002.name = "Reynatha";
        sa0002.balance = 30000;
        sa0002.deposit(20000);
        sa0002.interestRate = 0.03;
        sa0002.displayCustomer(0);

        sa0002.withdraw(5000);
        sa0002.deposit(2000);
        sa0002.calcInterest();

        System.out.println("======Obligasi======");
        Bond sa0003 = new Bond();
        sa0003.name = "Puturuhu";
        sa0003.balance = 5000;
        sa0003.rate = 0.05;


    }
}
