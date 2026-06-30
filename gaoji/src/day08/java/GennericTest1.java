package day08.java;

import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

/**
* @Description: 如何自定义泛型结构：泛型类、泛型接口；泛型方法。
 *  1. 关于自定义泛型类、泛型接口：
* @Author: bo.yang
* @Date:  2023/2/5 13:02
* @Param: 
* @return: 如何自定义泛型结构：泛型类、泛型接口；泛型方法。
*/
public class GennericTest1 {
    @Test
    public void test1(){
        //如果定义了泛型类，实例化没有指明类的泛型，则认为此泛型类型为Object类型
        //要求：如果大家定义了类是带泛型的，建议在实例化时要指明类的泛型。
        Order objectOrder = new Order();
        objectOrder.setOrderT(123);
        objectOrder.setOrderT("ABC");

//        建议：实例化时指明类的泛型
        Order<String> order = new Order<>("orderAA",1001,"order:aa");
        System.out.println(order);
    }
    @Test
    public void test2(){
        SubOrder sub1 = new SubOrder();
        //由于子类在继承带泛型的父类时，指明了泛型类型。则实例化子类对象时，不再需要指明泛型。
        sub1.setOrderT(1122);

        SubOrder1<String> sub2 = new SubOrder1<>();
        sub2.setOrderT("Order2....");
    }

    @Test
    public void test3(){
        ArrayList<String> list1 = null;
        ArrayList<Integer> list2 = null;
//        泛型不同的引用不能相互赋值
//        list2 = list1;
    }
//    测试泛型方法
    @Test
    public void test4(){
        Order<String> order = new Order<>();
        Integer[] arr = new Integer[]{1,2,3,4};
//        泛型方法在调用时，指明泛型参数的类型
        List<Integer> integers = order.copyFromArrayToList(arr);
        System.out.println(integers);
    }
}
