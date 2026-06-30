package day10.exer3;

public class Account {
    private int id; // 账号
    private double balance; // 余额
    private double annualInterestRate; // 年利率

    public Account(int id, double balance,double annualInterestRate){
        this.id = id;
        this.balance = balance;
        this.annualInterestRate = annualInterestRate;
    }

    public int getId() {
        return id;
    }

    public double getBalance() {
        return balance;
    }

    public double getAnnualInterestRate(){
        return annualInterestRate;
    }

    public void setId(int id){
        this.id = id;
    }

    public void setBalance(double balance){
        this.balance = balance;
    }

    public void setAnnuallInterestTate(double annuallInterestTate){
        this.annualInterestRate = annuallInterestTate;
    }

//    取钱
    public void withdraw(double amount){
        if (balance < amount) {
            System.out.println("余额不足提款失败");
            return;
        }
        balance -= amount;
        System.out.println("成功取出： " + amount);
    }

//    存钱
    public void depoist(double amount){
        if(amount > 0){
            balance += amount;
            System.out.println("成功存入：" + amount);
        }
    }
}
