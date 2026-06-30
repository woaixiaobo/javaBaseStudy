package day13.java;

/*
 * 面向对象特征之三：多态性
 *
 * 1.理解多态性：可以理解为一个事物的多种形态。
 * 2.何为多态性：
 *   对象的多态性：父类的引用指向子类的对象（或子类的对象赋给父类的引用）
 *
 * 3. 多态的使用：虚拟方法调用
 *   有了对象的多态性以后，我们在编译期，只能调用父类中声明的方法，但在运行期，我们实际执行的是子类重写父类的方法。
 *   总结：编译，看左边；运行，看右边。
 *
 * 4.多态性的使用前提：  ① 类的继承关系  ② 方法的重写
 *
 * 5.对象的多态性，只适用于方法，不适用于属性（编译和运行都看左边）
 */
public class PersionTest {
    public static void main(String[] args) {
        Person person = new Person();
        person.eat();

        Man man = new Man();
        man.eat();
        man.age = 25;
        man.earnMoney();

//        *****************************-
        System.out.println();
//          对象的多态性： 父类的引用指向子类的对象
        Person person1 = new Man();
//        Person person2 = new Woman();
//      多态的使用 ：当调用子父类同名同参数方法时，实际执行的是子类重写父类的方法-----虚拟方法调用
        person1.eat();
        person1.walk();

//        person1.earnMoney();

        System.out.println("*********************-");
//        不能调用子类特有的方法
        person1.name = "杨博";
//        person1.earnMoney();
//        person1.isSmoking = true;
//        有了对象的多态性后，内存中实际上是加载了子类特有额度属性和方法的，但是由于变量声明为父类类型，
//        导致编译时，只能调用父类声明的属性和方法。子类特有的属性和方法不能调用；

//        如何才能调用子类特有的属性和方法？
        Man m1 = (Man)person1;
        m1.earnMoney();
        m1.isSmoking = true;
        m1.eat();
        System.out.println("*********************-");
//        使用强转时，可能出现ClassCastException的异常。 强转类型错误
//        Woman w1 = (Woman)person1; // 男人不能转为女人
//        w1.goShopping();

        /*
         * instanceof关键字的使用
         *
         * a instanceof A:判断对象a是否是类A的实例。如果是，返回true；如果不是，返回false。
         *
         *
         *  使用情境：为了避免在向下转型时出现ClassCastException的异常，我们在向下转型之前，先
         *  进行instanceof的判断，一旦返回true，就进行向下转型。如果返回false，不进行向下转型。
         *
         *  如果 a instanceof A返回true,则 a instanceof B也返回true.
         *  其中，类B是类A的父类。
         */
        if(person1 instanceof Woman){
            Woman w1 = (Woman) person1;
            w1.goShopping();
            System.out.println("*******Woamn**********-");
        }

        if (person1 instanceof Man){
            Man m2 = (Man) person1;
            m2.earnMoney();
            System.out.println("*******Man**********-");
        }

        if (person1 instanceof Person){
            System.out.println("*******Person**********-");
        }

        if (person1 instanceof Object){
            System.out.println("*******Object**********-");
        }

//        练习：以下都是错误的
//        问题一： 编译时通过，运行不通过
//        Person person2 = new Woman();
//        Man m3 = (Man) person2;

//        也是不对的。因为 new 的是Person的对象，不可能调用子类Man的属性
//        Person person3 = new Person();
//        Man m4 = (Man) person3;

//        问题二： 编译时通过，运行也通过

//        通过 Object new的 Woman 的实例。此实例没有person类上的属性和方法，机试向下转型成功也调不到对应的方法。调方法时也会报错
//        Object obj = new Woman();
//        Person p = (Person) obj;
//        p.id;

//        问题三： 编译不通过
//        Man m5 = new Woman();
//        String str = new Date();
    }
}
