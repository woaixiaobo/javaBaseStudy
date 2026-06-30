package day02;
/**
 * String类型变量的使用
 * 1、String属于引用数据类型（不属于基本数据类型），翻译为：字符串
 * 2、声明String类型变量时，使用一对””、
 * 3、String可以和8种基本数据类型的变量做运算，且运算只能是连接运算 +
 * 4、运算结果仍然是String类型
 * */
public class StringTest {
    public static void main(String[] args){
        String s1 = "Hello Word!";
        System.out.println(s1);

        String s2= "a";
        String s3 = "";

//        char c = ''; //编译不通过，必须有内容就算是空格也行

        //********
        int number = 1001;
        String numberStr = "学号：";
        String info = numberStr + number; // + : 连接运算
        System.out.println((info));

        boolean b1 = true;
        String info1 = info + b1; // + : 连接运算
        System.out.println(info1);

        //********************************
//        练习1：
        char c = 'a';
        int num = 10;
        String str = "hello";
        System.out.println(c + num + str);
        System.out.println(c + str + num);
        System.out.println(c + (num + str));
        System.out.println((c + num) + str);
        System.out.println(str + c + num );
//        练习2：
//        注意： ''为char类型 使用’’做运算时会是加法, ””为string，使用””做运算时为字符串拼接
        System.out.println("*   *");
        System.out.println('*' + '\t' + '*');
        System.out.println('*' + "\t" + '*');
        System.out.println('*' + '\t' + "*");
        System.out.println('*' + ('\t' + "*"));

    }
}
