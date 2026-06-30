package day08.exer;

public class Persion {
    String name;
    int age;
    /**
    * sex: 1表明是男性
    * sex: 0表明是女性
     */
    int sex;

    public void study(){
        System.out.println("studing");
    }
    public void showAge(){
        System.out.println("age:" + age);
    }
    public int addAge(int i){
        return  age+=i;
    }
}
