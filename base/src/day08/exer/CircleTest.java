package day08.exer;

/*
 * 2.利用面向对象的编程方法，设计类Circle计算圆的面积。
 */
//测试类
public class CircleTest {
    public static void main(String[] args) {
        Circle c1 = new Circle();

        c1.radius = 1.1;

//        对应方式一
//        double area = c1.findArea();
//        System.out.println(area);

//        对应方拾二
        c1.findArea();
//        错误调用
         double areaError =  c1.findAeraError(3.14);
         System.out.println(areaError);
    }
}
//圆
class Circle{
//    属性
     double radius;
//     求圆的面积

//    方式一： 有返回值
//    public double findArea(){
//        double area  = Math.PI * radius * radius;
//        return  area;
//    }
//    方式二： 无返回值
    public void findArea(){
        double area = Math.PI * radius * radius;
        System.out.println("面积为: " + area);
    }
//    错误方式
    public double findAeraError(double r){
        double area = Math.PI * r * r;
        return  area;
    }
}