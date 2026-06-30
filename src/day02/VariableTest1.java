package day02;

/*
Java定义的数据类型

一、变量按照数据类型来分：

	基本数据类型：
		整型：byte \ short \ int \ long
		浮点型：float \ double
		字符型：char
		布尔型：boolean


	引用数据类型：
		类(class)
		接口(interface)
		数组(array)


二、变量在类中声明的位置：
		成员变量  vs  局部变量
*/
public class VariableTest1 {
	public static void main(String[] args){
//		1、整型： byte(1字节 = 8bit) short (2字节) int (4字节) long (4字节)
//		bute 范围：-128 - 127
		byte b1 = 12;
		byte b2 = -128;
//		编译不通过
//		byte b2 = 128;
		System.out.println((b1));
		System.out.println((b2));
//		2、声明long类型。必须以 l或者L结尾
//		3、定义类型时通常使用 int类型
		short s1 = 128;
		int i1 = 1234;
		long l1 = 345465464L;
		System.out.println(l1);

//		二：浮点型： float(4字节) \ double（8字节）
//		1、浮点型，标识带小数点的数值
//		2、float 表示数值的范围比long还大
		double d1 = 123.3;
		System.out.println((d1 + 1));
//		3、定义float类型变量时。变量要 f 或者F 结尾
		float f1 = 12.3F;
		System.out.println(f1);

//		三： 字符型：char（1字符 = 2字节）
//		1、定义 char 类型变量。通常使用一对 ‘’，内部只能写一个字符
		char c1 = 'a';
//		编辑不通过
//		char c1 = 'ab';
		System.out.println(c1);
//		2、表示方式 2.1声明一个字符 2.2 转义字符 2.3 直接使用Unicode 值来表示字符型常量
		char c2 = '\n'; // 换行符
		c2 = '\t'; // 制表符
		System.out.print("hello" + c2);
		System.out.println("Word");

		char c3 = '\u0043';
		System.out.println(c3);

//		四： 布尔型： boolean
//		1、只能取两个值之一： true、false
//		2、常常在条件判断、循环结构中使用
		boolean bb1 = true;
		System.out.println(bb1);

		boolean isMarried = true;
		if(isMarried){
			System.out.println("你就不能参加\"单身\"party了！ \\n很遗憾");
		}else{
			System.out.println("你可以多谈谈女朋友");
		}

	}
}