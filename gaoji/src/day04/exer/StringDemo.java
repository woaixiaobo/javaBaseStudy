package day04.exer;

import org.junit.Test;

public class StringDemo {
    /*
    将一个字符串进行反转。将字符串中指定部分进行反转。比如“abcdefg”反转为”abfedcg”

    方式一：转换为char[]
     */
    public String reverse(String str,int startInder,int endIndex){
        if(str == null) return null;
        char[] arr = str.toCharArray();
        for (int x = startInder,y = endIndex; x < y; x++,y--) {
            char temp = arr[x];
            arr[x] = arr[y];
            arr[y] = temp;
        }
        return new String(arr);
    }
    //方式二：使用String的拼接
    public String reverse1(String str,int startInder,int endIndex){
        if(str == null) return null;
        String reverseStr = str.substring(0,startInder);
        for (int i = endIndex; i >=startInder ; i--) {
            reverseStr += str.charAt(i);
        }
        reverseStr += str.substring(endIndex + 1);
        return reverseStr;
    }
//    方式三：使用StringBuffer/StringNuilde替换String
public String reverse2(String str,int startInder,int endIndex){
    if(str == null) return null;
    StringBuilder builder = new StringBuilder(str.length());
//    1、
    builder.append(str.substring(0,startInder));
//    2\
    for (int i = endIndex; i >=startInder ; i--) {
        builder.append(str.charAt(i));
    }
//    3
    builder.append(str.substring(endIndex + 1));
    return builder.toString();
}
    @Test
    public void testReverse(){
        String str = "abcdefg";
        String reverse = reverse(str, 2,5);
        System.out.println(reverse);
    }
}
