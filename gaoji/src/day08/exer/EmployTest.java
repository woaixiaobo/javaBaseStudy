package day08.exer;

import org.junit.Test;

import java.util.Comparator;
import java.util.Iterator;
import java.util.TreeSet;

public class EmployTest {
//    问题二：按照生日的先后顺序
    @Test
    public void test2(){
        TreeSet<Employee> set = new TreeSet<>(new Comparator<Employee>() {
//            使用泛型后的写法
            @Override
            public int compare(Employee o1, Employee o2) {
                MyDate birthday =  o1.getBirthday();
                MyDate birthday1 = o2.getBirthday();
                return birthday.compareTo(birthday1);
            }
//            使用泛型前的写法
//            @Override
//            public int compare(Object o1, Object o2) {
//                if (o1 instanceof Employee && o2 instanceof Employee){
//                    Employee e1 = (Employee) o1;
//                    Employee e2 = (Employee) o2;
//
//                    MyDate birthday = e1.getBirthday();
//                    MyDate birthday1 = e2.getBirthday();
//                    int minusYear = birthday.getYear() - birthday1.getYear();
//                    if (minusYear != 0){
//                        return minusYear;
//                    }
//                    int minusMonth = birthday.getMonth() - birthday1.getMonth();
//                    if (minusMonth != 0){
//                        return minusMonth;
//                    }
//                    return birthday.getDay() - birthday1.getDay();
//                }
//                throw new RuntimeException("传入的数据类型不一样");
//            }
        });
        Employee e1 = new Employee("liudehua",55,new MyDate(1965,2,4));
        Employee e2 = new Employee("zhangxueyou",43,new MyDate(1987,5,4));
        Employee e3 = new Employee("guofucheng",44,new MyDate(1987,1,4));
        Employee e4 = new Employee("liangzhaowei",51,new MyDate(1954,5,4));
        Employee e5 = new Employee("liming",21,new MyDate(1911,5,4));

        set.add(e1);
        set.add(e2);
        set.add(e3);
        set.add(e4);
        set.add(e5);

        Iterator<Employee> iterator = set.iterator();
        while (iterator.hasNext()){
            System.out.println(iterator.next());
        }
    }
//    问题一：使用自然排序
    @Test
    public void test1(){
        TreeSet<Employee> set = new TreeSet<Employee>();
        Employee e1 = new Employee("liudehua",55,new MyDate(1965,5,4));
        Employee e2 = new Employee("zhangxueyou",43,new MyDate(1987,5,4));
        Employee e3 = new Employee("guofucheng",44,new MyDate(1987,5,4));
        Employee e4 = new Employee("liangzhaowei",51,new MyDate(1954,5,4));
        Employee e5 = new Employee("liming",21,new MyDate(1978,5,4));

        set.add(e1);
        set.add(e2);
        set.add(e3);
        set.add(e4);
        set.add(e5);

        Iterator<Employee> iterator = set.iterator();
        while (iterator.hasNext()){
            System.out.println(iterator.next());
        }

    }
}
