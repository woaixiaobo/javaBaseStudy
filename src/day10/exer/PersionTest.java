package day10.exer;

/*
 * 在PersonTest类中实例化Person类的对象b，
 * 调用setAge()和getAge()方法，体会Java的封装性。
 *
 */
public class PersionTest {
    public static void main(String[] args) {
        Persion p1 = new Persion();
//        p1.age = 1; // 编译不通过
        p1.setAge(12);
        System.out.println(p1.getAge());

        Persion p2 = new Persion("ammeng", 23);
        System.out.println("name = " + p2.getName() + ",age = " + p2.getAge());

    }
}
