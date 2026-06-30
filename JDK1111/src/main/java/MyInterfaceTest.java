package main.java;

public interface MyInterfaceTest {
    /*如下的三个方法的权限修饰符都丨public*/
    void methodAbstract();
    static void methodStatic(){
        System.out.println("我是接口中的静态方法");
    }
    default void methodDefault(){
        System.out.println("我是接口中的默认方法");
    }
    private void methodPrivate(){
        System.out.println("我是接口中是私有方法");
    }
}
