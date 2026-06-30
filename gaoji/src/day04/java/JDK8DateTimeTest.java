package day04.java;

import org.junit.Test;

import java.time.*;
import java.util.Date;

/**
* @Description: jdk 8中日期时间API的测试
* @Author: bo.yang
* @Date:  2023/1/15 15:45
* @Param: 
* @return: jdk 8中日期时间API的测试
*/
public class JDK8DateTimeTest {
    @Test
    public void testDate(){
//        偏移量
        Date date = new Date(2020 - 1900,9 -1,8);
        System.out.println(date);
    }
     /*
    LocalDate、LocalTime、LocalDateTime 的使用
    说明：
        1.LocalDateTime相较于LocalDate、LocalTime，使用频率要高
        2.类似于Calendar
     */
    @Test
    public void test1(){
        LocalDate localDate = LocalDate.now();
        LocalTime localTime = LocalTime.now();
        LocalDateTime localDateTime = LocalDateTime.now();

        System.out.println(localDate);
        System.out.println(localTime);
        System.out.println(localDateTime);

//        of() 设置指定的年、月、日、时、分、秒。没有偏移量
        LocalDateTime localDateTime1 = LocalDateTime.of(2020,10,1,8,30);
        System.out.println(localDateTime1);

//        getXxx()
        System.out.println(localDateTime.getDayOfMonth());
        System.out.println(localDateTime.getDayOfWeek());
        System.out.println(localDateTime.getMonth());
        System.out.println(localDateTime.getMonthValue());
        System.out.println(localDateTime.getMinute());

//      体现不可变性
        LocalDate localDate1 = localDate.withDayOfMonth(22);
        System.out.println(localDate1);
        System.out.println(localDate);
    }

    /**
    * @Description: Instant 类似 Date
    * @Author: bo.yang
    * @Date:  2023/1/15 16:09
    * @Param: []
    * @return: Instant 类似 Date
    */
    @Test
    public void test2(){
//        now(): 获取本初子母线对应的标准时间
        Instant instant = Instant.now();
        System.out.println(instant);
//      添加时间偏移量
        OffsetDateTime offsetDateTime = instant.atOffset(ZoneOffset.ofHours(8));
        System.out.println(offsetDateTime);

//        获取对应的毫秒数
        long l = instant.toEpochMilli();
        System.out.println(l);

//      ofEpochMilli 通过给定的毫秒数，获取 Instance实例
        Instant instant1 = Instant.ofEpochMilli(1673770104649L);
        System.out.println(instant1);
    }
}
