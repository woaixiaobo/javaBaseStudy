package day10.exer1;

public class TirAngleTest {
    public static void main(String[] args) {
        TirAngle t1 = new TirAngle();
        t1.setBase(2.0);
        t1.setHeight(2.4);
        System.out.println("base : " + t1.getBase() + "height : " + t1.getHeight());

        TirAngle t2 = new TirAngle(5.1,5.6);
        System.out.println("base : " + t2.getBase() + "height : " + t2.getHeight());
    }
}
