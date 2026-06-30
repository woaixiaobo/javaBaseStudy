package day13.java;

import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class Java11Test3 {
    //java9新特性十：Stream API的加强
    @Test
    public void test1(){
        List<Integer> list = Arrays.asList(23, 43, 45, 55, 51, 54, 32, 2, 45, 87, 7);
        //takeWhile 返回从开头开始的按照指定规则尽量多的元素
//        list.stream().takeWhile(x -> x < 60).forEach(System.out::println);
        //dropWhile():与 takeWhile 相反，返回剩余的元素。
        list.stream().takeWhile(x -> x<60).forEach(System.out::println);
        System.out.println();
        list.stream().dropWhile(x -> x<60).forEach(System.out::println);

    }
    @Test
    public void test2(){
        //of()参数中的多个元素，可以包含null值
        Stream<Integer> integerStream = Stream.of(1, 2, 3,null);
        integerStream.forEach(System.out::println);

        //of()参数不能存储单个null值。否则，报异常
//        Stream<Object> objectStream = Stream.of(null);
//        objectStream.forEach(System.out::println);
        System.out.println();
        //ofNullable()：形参变量是可以为null值的单个元素
        Integer i = 10;
        i = null;
        Stream<Integer> i1 = Stream.ofNullable(i);
        long count = i1.count();
        System.out.println(count);
    }
    @Test
    public void test3(){
        Stream.iterate(0,x -> x+1).limit(10).forEach(System.out::println);

//        java9以上的
        Stream.iterate(0,x -> x < 100,x->x+1).forEach(System.out::println);
    }

    //java9新特性十一：Optional提供了新的方法stream()
    @Test
    public void test4(){
        List<String> list = new ArrayList<>();
        list.add("Tom");
        list.add("Jerry");
        list.add("Tim");

        Optional<List<String>> optional = Optional.ofNullable(list);
        Stream<List<String>> stream = optional.stream();
//        long count = stream.count();
//        System.out.println(count);
        stream.flatMap(x -> x.stream()).forEach(System.out::println);

    }
}
