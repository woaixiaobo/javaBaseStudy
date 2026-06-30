package day11;

public class Student extends Persion{
//    String name;
//    int age;
    String major;

    public Student(String name,int age,String major){
        this.name = name;
//		this.age = age;
//        私有属性需要通过封装性来获取
        setAge(age);
        this.major = major;
    }
//    public void eat(){
//        System.out.println("可以吃");
//    }
//    public void sleep(){
//        System.out.println("可以睡觉");
//    }
    public void study(){
        System.out.println("学习");
    }
    public void show(){
        System.out.println("name:" + name + ",age:" + getAge());
    }
}
