package day13.java1;

import java.sql.Date;

/*
 * Object类中toString()的使用：
 *
 * 1. 当我们输出一个对象的引用时，实际上就是调用当前对象的toString()
 *
 * 2. Object类中toString()的定义：
 *   public String toString() {
        return getClass().getName() + "@" + Integer.toHexString(hashCode());
     }
 *
 * 3. 像String、Date、File、包装类等都重写了Object类中的toString()方法。
 *    使得在调用对象的toString()时，返回"实体内容"信息
 *
 * 4. 自定义类也可以重写toString()方法，当调用此方法时，返回对象的"实体内容"
 */
public class ToStringTest {
    public static void main(String[] args) {
        Customer customer1 = new Customer("ameng", 27);
        System.out.println(customer1.toString()); // day13.java1.Customer@4554617c ==>重写后 Customer[name = ameng,age = 27]

        String str = new String("MM");
        System.out.println(str); // MM

        Date date = new Date(1231231313L);
        System.out.println(date.toString()); // 970-01-15
    }
}
