package day10.java1;

import java.net.MalformedURLException;
import java.net.URL;

/**
* @Description: URL网络编程
* @Author: bo.yang
* @Date:  2023/2/12 15:26
* @Param:
* @return: URL网络编程
 * URL网络编程
 * 1.URL:统一资源定位符，对应着互联网的某一资源地址
 * 2.格式：
 *  http://localhost:8080/examples/beauty.jpg?username=Tom
 *  协议   主机名    端口号  资源地址           参数列表
 *
*/
public class UrlTest {
    public static void main(String[] args){
        URL url = null;
        try {
            url = new URL("http://localhost:8080/examples/beauty.jpg?username=Tom");
            //            public String getProtocol(  )     获取该URL的协议名
            System.out.println(url.getProtocol());
    //            public String getHost(  )           获取该URL的主机名
            System.out.println(url.getHost());
    //            public String getPort(  )            获取该URL的端口号
            System.out.println(url.getPort());
    //            public String getPath(  )           获取该URL的文件路径
            System.out.println(url.getPath());
    //            public String getFile(  )             获取该URL的文件名
            System.out.println(url.getFile());
    //            public String getQuery(   )        获取该URL的查询名
            System.out.println(url.getQuery());
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }

    }
}
