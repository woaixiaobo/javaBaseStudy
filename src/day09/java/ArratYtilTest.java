package day09.java;

import day09.java.ArrayUtil;

public class ArratYtilTest {
    public static void main(String[] args) {
        ArrayUtil util = new ArrayUtil();
        int[] arr = new int[]{32,32,32,5,3,54,654,-98,0,-53,5};
        int max = util.getMax(arr);
        System.out.println("最大值为：" + max);

//        System.out.println("排序前：");
//        util.print(arr);
//
//        util.sort(arr);
//        System.out.println("排序后：" );
//        util.print(arr);

        System.out.println("查找：");
        int index = util.getIndex(arr, 5);
        if(index > 0){
            System.out.println("找到啦");
        }else{
            System.out.println("未找到");
        }

//        util.reverse(arr);
    }
}
