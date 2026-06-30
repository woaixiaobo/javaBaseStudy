package main.java;

public class MyInterfaceImpl implements MyInterfaceTest{
    @Override
    public void methodAbstract() {

    }

//    @Override
//    public void methodDefault() {
//        MyInterfaceTest.super.methodDefault();
//    }
    public static void main(String[] args) {
        System.out.println("xxxx");
    //    接口中的静态方法只能由接口自己调用
        MyInterfaceTest.methodStatic();
    //    接口的实现类不能调用接口的静态方法
    //    MyInterfaceImpl.methodStatic();

        MyInterfaceImpl myInterface = new MyInterfaceImpl();
        myInterface.methodDefault();
    }
}
