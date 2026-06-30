package day02.java2;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

/**
* @Description:
 * 创建线程的方式三：实现Callable接口。 --- JDK 5.0新增
 *
 *
 * 如何理解实现Callable接口的方式创建多线程比实现Runnable接口创建多线程方式强大？
 * 1. call()可以有返回值的。
 * 2. call()可以抛出异常，被外面的操作捕获，获取异常的信息
 * 3. Callable是支持泛型的
 *
* @Author: bo.yang
* @Date:  2023/1/8 10:42
* @Param:
* @return:
*/
// 1、创建一个实现 Callable 的实现类
class NumThread implements Callable{
//    2、实现 call 方法，将次线程需要执行的操作声明在call中
    @Override
    public Object call() throws Exception {
        int sum = 0;
        for (int i = 0; i < 100; i++) {
            if(i %2 == 0){
                System.out.println(i);
                sum += i;
            }
        }
        return sum;
    }
}

public class ThreadNew {
    public static void main(String[] args) {
//        3、创建 calltable 接口实现类的对象
        NumThread numThread = new NumThread();
//        4、将次Callable接口实现类的对象作为传递到 FutureTask 构造器中，创建 FutureTask 的对象
        FutureTask future = new FutureTask(numThread);
//        5、将 FutureTask 的对象作为参数传递到Thread的构造器中，创建Thread对象，并调用start
        Thread thread = new Thread(future);
        thread.start();

        try {
//            6、获取Callable中call方法的返回值
//            get方法返回值即为 FutureTask 构造器参数Callable 实现类重写的 call（）的返回值
            Object sum = future.get();
            System.out.println("综合为：" + sum);
        } catch (InterruptedException e) {
            e.printStackTrace();
        } catch (ExecutionException e) {
            e.printStackTrace();
        }
    }
}
