package day10.exer2;

public class BoyGirlTest {
    public static void main(String[] args) {
        Boy boy = new Boy("杨博",23);
        boy.shout();

        Girl girl = new Girl("胡雪梦", 27);
        girl.marry(boy);

        Girl girl1 = new Girl("阿梦", 28);
        int compaer = girl.compaer(girl1);
        if (compaer > 0) {
            System.out.println(girl.getName() + "大");
        }else if(compaer < 0){
            System.out.println(girl1.getName() + "大");
        }else{
            System.out.println("一样大");
        }
    }
}
