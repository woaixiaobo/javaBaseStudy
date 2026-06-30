package day02.java;

/**
* @Description:  使用同步方法处理继承Thread类的方式中的线程安全问题
* @Author: bo.yang
* @Date:  2023/1/7 14:32
* @Param: 
* @return:  使用同步方法处理继承Thread类的方式中的线程安全问题
*/
class Window4 extends Thread{
    private static int ticket = 100;

    private static synchronized void show(){//同步监视器：Window4.class
        //private synchronized void show(){ //同步监视器：t1,t2,t3。此种解决方式是错误的
        if(ticket > 0){
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println(Thread.currentThread().getName() + ":卖票，票号为：" + ticket);
            ticket--;
        }
    }
    @Override
    public void run() {
        while (true){
           show();
        }
    }
}
public class WindowTest4 {
    public static void main(String[] args) {
        Window4 window1 = new Window4();
        Window4 window2 = new Window4();
        Window4 window3 = new Window4();

        window1.setName("窗口1");
        window2.setName("窗口2");
        window3.setName("窗口3");

        window1.start();
        window2.start();
        window3.start();
    }
}
