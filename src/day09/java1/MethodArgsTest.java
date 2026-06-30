package day09.java1;

import java.util.Arrays;

public class MethodArgsTest {
    public static void main(String[] args) {
        MethodArgsTest test = new MethodArgsTest();
        test.show(12);
        test.show("hello","world");

    }
    public void show(int i){

    }
    public void show(String s){
        System.out.println("show(String)");
    }
    public void show(String ... sts){
        System.out.println("show(String...sts)");
        System.out.println(Arrays.toString(sts));
        for (int i = 0; i < sts.length; i++) {
            System.out.println(sts[i]);
        }
    }
//    错误的方式  Vararg parameter must be the last in the list
//    public void show(String ... sts, int i){
//        System.out.println("show(String...sts)");
//    }
}
