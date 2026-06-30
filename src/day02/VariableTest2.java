package day02;

/*
* 基本数据类型之间的运算规则
*
* 前提： 这里讨论的只是7中基本数据类型变量间的运算。不包含boolean类型的。
*
* 1、自动类型提升：
* 当容量小的数据类型的变量与容量大的数据类型的变量做运算时，结果自动提升为容量大的数据类型。
*   byte、char、short --> int --> long --> float --> double
* 特别的： 当byte、char、short三种类型做运算时结果为 int 类型
*
* 2、强制类型转换：
*
* 说明： 此时的容量大小指的是，表示熟的范围的大小，比如 float容量大于long容量
* */
public class VariableTest2 {
    public  static void  main(String[] args){

        byte b1 = 2;
        int i1 = 129;
//        编译不通过
//        byte b2 = b1 + i1;
        int b2 = b1 + i1;
        long l1 = b1 + i1;
        System.out.println(b2);

        float f = b1 + i1;
        System.out.println(f);

        short s1 = 123;
        double d1 = s1;
        System.out.println(d1);

        //**************************************
        char c1 = 'a';
        int i3 = 10;
        int i4 = c1 + i3;
        System.out.println(i4);
    }

}
