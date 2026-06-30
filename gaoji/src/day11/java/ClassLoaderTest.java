package day11.java;

import org.junit.Test;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ClassLoaderTest {
    @Test
    public void test1(){
//        对于自定义类，使用系统类加载器进行加载
        ClassLoader classLoader = ClassLoaderTest.class.getClassLoader();
        System.out.println(classLoader);
//      调用系统类加载器的 getParent 获取拓展类加载器
        ClassLoader parent = classLoader.getParent();
        System.out.println(parent);
//      调用拓展类的加载器 getParent 无法获取引导类加载器
//        引导类加载器主要负责加载java的核心类库，无法加载自定义类的
        ClassLoader parent1 = parent.getParent();
        System.out.println(parent1);

        ClassLoader constructor = String.class.getClassLoader();
        System.out.println(constructor);
    }

    /*
    Properties：用来读取配置文件。

     */
    @Test
    public void test2() throws IOException {
        Properties pros = new Properties();
//        此时的文件默认在当前的module下
//        读取配置文件方式一
//        FileInputStream fis = new FileInputStream("jdbc.properties");
//        pros.load(fis);

//        方拾二：使用ClassLoader
//        配置文件默认识别为 当前module下的src下
        ClassLoader classLoader = ClassLoaderTest.class.getClassLoader();
        InputStream is = classLoader.getResourceAsStream("day11/jdbc1.properties");
        pros.load(is);

        String user = pros.getProperty("name");
        String password = pros.getProperty("password");
        System.out.println("name = " + user + ",password=" + password);
    }
}
