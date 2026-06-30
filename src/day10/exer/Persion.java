package day10.exer;

/*
 * 1.创建程序,在其中定义两个类：Person和PersonTest类。定义如下：
 * 用setAge()设置人的合法年龄(0~130)，用getAge()返回人的年龄。
 *
 * 2.练习2：
 * 2.1. 在前面定义的Person类中添加构造器，利用构造器设置所有人的age属性初始值都为18。
 * 2.2. 修改上题中类和构造器，增加name属性,使得每次创建Person对象的同时初始化对象的age属性值和name属性值。

 *
 */
public class Persion {
    private int age;
    private String name;
//    构造器
    public Persion(){
        age = 18;
    }
    public Persion(String n,int a){
        age = a;
        name = n;
    }
    public void setAge(int a){
        if(a < 0 && a > 130){
//            throw new RuntimeException("输入的数据非法!");
            System.out.println("输入的数据非法!");
            return;
        }
        age = a;
    }
    public int getAge(){
        return age;
    }
    public void setName(String n){
        name = n;
    }
    public String getName(){
        return name;
    }
//    不可以这么写 因为目的不明确
//    public int doAge(int a){
//        age = a;
//        return age;
//    }
}
