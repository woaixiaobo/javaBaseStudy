package day04.java;

import org.junit.Test;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.time.temporal.TemporalAccessor;
import java.util.Calendar;
import java.util.Date;

/**
* @Description:
 * jdk 8之前的日期时间的API测试
 * 1. System类中currentTimeMillis();
 * 2. java.util.Date和子类java.sql.Date
 * 3. SimpleDateFormat
 * 4. Calendar
 *
* @Author: bo.yang
* @Date:  2023/1/15 13:26
* @Param:
* @return:
*/
public class DateTimeTest {
    /*
    SimpleDateFormat的使用：SimpleDateFormat对日期Date类的格式化和解析

    1.两个操作：
    1.1 格式化：日期 --->字符串
    1.2 解析：格式化的逆过程，字符串 ---> 日期

    2.SimpleDateFormat的实例化

     */
    @Test
    public void test1() throws ParseException {
//        实例化SimpleDateFormat,使用默认构造器
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat();
//        格式化：日期---》字符串
        Date date = new Date();
//        System.out.println(date);
        String format = simpleDateFormat.format(date);
        System.out.println(format);

//        解析：格式化的逆过程，字符串--》日期
        String str = "23-1-15 下午1:31";
        Date parse = simpleDateFormat.parse(str);
        System.out.println(parse);
//        **************指定格式进行格式化和解析，调用代餐的构造器***************-
//        SimpleDateFormat simpleDateFormat1 = new SimpleDateFormat("yyyyy.MMMMM.dd GGG hh:mm aaa");
        SimpleDateFormat simpleDateFormat1 = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
//        格式化
        String format1 = simpleDateFormat1.format(date);
        System.out.println(format1);
//        解析:要求字符串必须符合 SimpleDateFormat 识别的格式
//        否则抛异常
        Date parse1 = simpleDateFormat1.parse("2023-01-15 01:34:51");
        System.out.println(parse1);
    }
    /*
    练习一：字符串"2020-09-08"转换为java.sql.Date

    练习二："三天打渔两天晒网"   1990-01-01  xxxx-xx-xx 打渔？晒网？

    举例：2020-09-08 ？ 总天数

    总天数 % 5 == 1,2,3 : 打渔
    总天数 % 5 == 4,0 : 晒网

    总天数的计算？
    方式一：( date2.getTime() - date1.getTime()) / (1000 * 60 * 60 * 24) + 1
    方式二：1990-01-01  --> 2019-12-31  +  2020-01-01 -->2020-09-08
     */
    @Test
    public void testExer() throws ParseException {
        String birth = "2020-09-08";

        SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd");
        Date date = sdf1.parse(birth);
        System.out.println(date);

        java.sql.Date birthDate = new java.sql.Date(date.getTime());
        System.out.println(birthDate);
    }

    @Test
    public void test2(){
        //1.实例化
        //方式一：创建其子类（GregorianCalendar）的对象
        //方式二：调用其静态方法getInstance()
        Calendar calendar = Calendar.getInstance();
        System.out.println(calendar.getClass());
//        2、常用方法
//        get
        int i = calendar.get(Calendar.DAY_OF_MONTH);
        System.out.println(i);
        System.out.println(calendar.get(Calendar.DAY_OF_YEAR));
//        set
        calendar.set(Calendar.DAY_OF_MONTH,22);
        i = calendar.get(Calendar.DAY_OF_MONTH);
        System.out.println(i);
        //add()
        calendar.add(Calendar.DAY_OF_MONTH,-3);
        i = calendar.get(Calendar.DAY_OF_MONTH);
        System.out.println(i);

        //getTime():日历类---> Date
        Date date = calendar.getTime();
        System.out.println(date);

        //setTime():Date ---> 日历类
        Date date1 = new Date();
        calendar.setTime(date1);
        i = calendar.get(Calendar.DAY_OF_MONTH);
        System.out.println(i);
    }

    /**
    * @Description: DateTimeFormatter:格式化或解析日期、时间
     *     类似于SimpleDateFormat
    * @Author: bo.yang
    * @Date:  2023/1/15 16:10
    * @Param:
    * @return:
    */

    @Test
    public void test3(){
        //        方式一：预定义的标准格式。如：ISO_LOCAL_DATE_TIME;ISO_LOCAL_DATE;ISO_LOCAL_TIME

        DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
//        格式化
        LocalDateTime localDateTime = LocalDateTime.now();
        String format = formatter.format(localDateTime);
        System.out.println(localDateTime);
        System.out.println(format);

//        解析
        TemporalAccessor parse = formatter.parse("2023-01-15T16:20:13.446");
        System.out.println(parse);


        //        方式二：
        //        本地化相关的格式。如：ofLocalizedDateTime()
        //        FormatStyle.LONG / FormatStyle.MEDIUM / FormatStyle.SHORT :适用于LocalDateTime

        DateTimeFormatter formatter1 = DateTimeFormatter.ofLocalizedDateTime(FormatStyle.LONG);
//        格式化
        String format1 = formatter1.format(localDateTime);
        System.out.println(format1);

//      本地化相关的格式。如：ofLocalizedDate()
//      FormatStyle.FULL / FormatStyle.LONG / FormatStyle.MEDIUM / FormatStyle.SHORT : 适用于LocalDate
        DateTimeFormatter formatter2 = DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM);
        String format2 = formatter2.format(LocalDate.now());
        System.out.println(format2);

        //       重点： 方式三：自定义的格式。如：ofPattern(“yyyy-MM-dd hh:mm:ss”)
        DateTimeFormatter formatter3 = DateTimeFormatter.ofPattern("yyy-MM-dd hh:mm:ss");
//        格式化
        String format3 = formatter3.format(LocalDateTime.now());
        System.out.println(format3);

//        解析
        TemporalAccessor format4 = formatter3.parse("2023-01-15 04:28:07");
        System.out.println(format4);

    }

}
