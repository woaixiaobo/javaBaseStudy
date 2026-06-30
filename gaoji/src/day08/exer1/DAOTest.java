package day08.exer1;

import java.util.List;

public class DAOTest {
    public static void main(String[] args) {
        DAO<User> dao = new DAO<>();
        dao.save("1001", new User(1001,34,"杨博"));
        dao.save("1002", new User(1002,20,"阿梦"));
        dao.save("1003", new User(1003,25,"嘎嘎嘎"));

        dao.update("1003", new User(1003,30,"打你"));

        dao.delete("1002");

        List<User> list = dao.list();
//        System.out.println(list);
        list.forEach(System.out::println);
    }
}
