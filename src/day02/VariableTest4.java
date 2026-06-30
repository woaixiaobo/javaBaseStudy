package day02;

public class VariableTest4 {
    public static void main(String[] args){
//        1、编码情况1
        long l = 12312;
        System.out.println((l)); // 编译成功
//        编译失败 过大的整数 需加L
//        long l1 = 23456456456464654;
        long l1 = 23456456456464654L;
        System.out.println((l1));

//        编译失败 需加F
//        float f1 = 12.3;
        float f1 = 12.3F;
        System.out.println(f1);

//        2、编码情况2：
//        整型常量，默认类型为int
//        浮点型常量 ， 默认为double型
/*
        注意： 若定义类型是不加L或者F则会出现类型转换，比如long l = 12312;可以成功是因为 12312 在int的数值范围内,long类型比int类型容量大所以不会报错，但是当定义的值超出int的范围时便会报错
        float f1 = 12.3; 会直接报错，因为默认为double类型，double比float容量大，类型转换时只能向容量大的类型转换，除非使用强转或者直接定义正确的类型加F
* */
    }
}
