package day10.exer4;

public class Bank {
    private Customer[] customers; // 存放多个客户的数组
    private int numberofCustomers; //记录客户的个数

    public Bank(){
        customers = new Customer[10];
    }

//    添加客户
    public void addCustomer(String f, String l){
        Customer cust = new Customer(f,l);
//        customers[numberofCustomers] = cust;
//        numberofCustomers++;
//        或
        customers[numberofCustomers++] = cust;

    }

//    获取客户的个数
    public int getNumberofCustomers(){
        return this.numberofCustomers;
    }

//    获取指定位置上的客户
    public Customer getCustomer(int index){
        if(index >=0 && index < numberofCustomers){
            return customers[index];
        }
        return null;
    }
}
