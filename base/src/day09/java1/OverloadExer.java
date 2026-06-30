package day09.java1;

/*
 * 方法的重载（overload）  loading...
 *
 * 1.定义：在同一个类中，允许存在一个以上的同名方法，只要它们的参数个数或者参数类型不同即可。
 *
 *  "两同一不同":同一个类、相同方法名
 *            参数列表不同：参数个数不同，参数类型不同
 *
 * 2. 举例：
 *    Arrays类中重载的sort() / binarySearch()
 *
 * 3.判断是否是重载：
 *    跟方法的权限修饰符、返回值类型、形参变量名、方法体都没有关系！
 *
 * 4. 在通过对象调用方法时，如何确定某一个指定的方法：
 *      方法名 ---> 参数列表
 */
public class OverloadExer {
    public static void main(String[] args) {
        OverloadExer test = new OverloadExer();
        test.getSum(1,2);
    }
//    如下四个方法构成了重载
    public void getSum(int i,int j){
        System.out.println("我是1");
        System.out.println(i + j);
    }
    public void getSum(double i,double j){
        System.out.println("我是2");
        System.out.println(i + j);
    }
    public void getSum(String s,int i){
        System.out.println("我是3");
    }
    public void getSum(int s,String i){
        System.out.println("我是4");
    }
//    public int getSum(int i,int j){
//        return 0;
//    }
//    public int getSum(int m,int n){
//
//    }
//    public int getSum(int i,int j){
//
//    }

}
