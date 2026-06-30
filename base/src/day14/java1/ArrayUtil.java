package day14.java1;

/*
 * 自定义数组的工具类
 *
 */
public class ArrayUtil {
//    求数组的最大值
    public static int getMax(int[] arr){
        int maxValue = 0;
        for (int i = 0;i<arr.length;i++){
            if(maxValue<arr[i]) maxValue = arr[i];
        }
        return maxValue;
    }
//    求数组的最小值
    public static int getMin(int[] arr){
        int minValue = arr[0];
        for (int i = 0;i< arr.length;i++){
            if(arr[i]<minValue) minValue = arr[i];
        }
        return minValue;
    }
//    求数组的总和
    public static int getSum(int[] arr){
        int totalValue = 0;
        for (int i = 0;i< arr.length;i++){
            totalValue += arr[i];
        }
        return totalValue;
    }
//    求数组的平均值
    public static int getAvg(int[] arr){
        int avgValue = getSum(arr) / arr.length;
        return 0;
    }
//    如下两个同名方法构成了重载
//    翻转数组
    public static void reverse(int[] arr){
        for(int i = 0;i < arr.length / 2;i++){
            int temp = arr[i];
			arr[i] = arr[arr.length - i -1];
			arr[arr.length - i -1] = temp;
		}
    }
//    public void reverse(String[] arr){
//
//    }
//    复制数组
    public static int[] copy(int[] arr){
        int[] arr1 = new int[arr.length];
        for(int i = 0;i < arr1.length;i++){
            arr1[i] = arr[i];
        }
        return arr1;
    }
//    数组排序
    public static void sort(int[] arr){
        for(int i = 0;i < arr.length - 1;i++){
            for(int j = 0;j < arr.length - 1 - i;j++){
                if(arr[j] > arr[j + 1]){
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }

        }
    }
//    遍历数组
    public static void print (int[] arr){
        for(int i = 0;i < arr.length;i++){
            System.out.print(arr[i] + "\t");
        }
        System.out.println();
    }
//    查找指定元素
    public static int getIndex(int[] arr,int dest){
//        线性查找
        for(int i = 0;i < arr.length;i++){
            if(dest == arr[i]){
                return i;
            }
        }
        return -1; // 返回一个负数，表示没找到
    }
}
