package day15.exer3;

public class ComparableCirleTest {
    public static void main(String[] args) {

        ComparableCircle comparableCircle1 = new ComparableCircle(3.4);
        ComparableCircle comparableCircle2 = new ComparableCircle(3.6);

        int compareValue = comparableCircle1.compareTo(comparableCircle2);
        if (compareValue > 0){
            System.out.println("c1对象大");
        }else if(compareValue < 0){
            System.out.println("c2对象大");
        }else{
            System.out.println("c1与c2一样大");
        }

        int compareValue1 =  comparableCircle1.compareTo(new String("AA"));
        System.out.println(compareValue1);
    }
}
