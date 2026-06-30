package day11;

public class Persion extends Creature{
    String name;
     private int age;
    public Persion(){

    }
    public Persion(String name,int age){
        this.name = name;
        this.age = age;
    }

    public void eat(){
        System.out.println("可以吃");
    }
    public void sleep(){
        System.out.println("可以睡觉");
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getAge() {
        return age;
    }
}
