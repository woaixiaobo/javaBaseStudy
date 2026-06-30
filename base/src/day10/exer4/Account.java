package day10.exer4;

public class Account {
    private double balance;

    public Account(double init_balance){
        this.balance = init_balance;
    }

    public double getBalance(){
        return balance;
    }

    public void setBalance(double balance){
        this.balance = balance;
    }

    public void deposit(double amount){
        if(amount > 0){
            this.balance += amount;
            System.out.println("存款成功：" + amount);
        }
    }

    public void withDraw(double amount){
        if(this.balance >= amount){
            this.balance -= amount;
            System.out.println("取款成功："+  amount);
        }else {
            System.out.println("余额不足，取款失败！");
        }
    }
}
