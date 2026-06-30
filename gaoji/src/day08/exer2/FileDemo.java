package day08.exer2;

import org.junit.Test;

import java.io.File;
import java.io.IOException;

public class FileDemo {
    @Test
    public void test1() throws IOException {
        File file = new File("d:\\java\\io\\io1\\hello.txt");
        System.out.println(file.getParent());
//        创建一个与file同目录下的另一个文件，文件名为 haha.txt
        File file1 = new File(file.getParent(), "haha.txt");
        boolean newFile = file1.createNewFile();
        if(newFile){
            System.out.println("创建成功");
        }
    }
}
