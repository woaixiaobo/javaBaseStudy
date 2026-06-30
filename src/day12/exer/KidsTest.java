package day12.exer;

/*
 * 定义类KidsTest，在类的main方法中实例化Kids的对象someKid，用该对象访问其父类的成员变量及方法。

 */
public class KidsTest {
    public static void main(String[] args) {
        Kids kids = new Kids(12);
        kids.pritAge();

        kids.setSalary(0);
        kids.setSex(1);

        kids.employeed();
        kids.manOrWoman();
    }
}
