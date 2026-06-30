package day14.java;

import org.junit.Test;

public class ReviewTest {

//    //关于toString()
    @Test
    public void test3(){
        String s = "abc";
        s = null;
        System.out.println(s); // null  因为里边有个保护机制
//        System.out.println(s.toString()); // 报错
    }
    //区别手动写的和自动生成的equals()
    @Test
    public void test2(){
        Person p = new Person("Tom", 12);
        Man m = new Man("Tom", 12);

        System.out.println(p.equals(m));
    }
    @Test
    public void test1(){
        int[] arr = new int[]{1,2,3};
        print(arr);

        System.out.println(arr.getClass().getSuperclass());
    }

    public void print(Object obj){
        System.out.println(obj);
    }
}
