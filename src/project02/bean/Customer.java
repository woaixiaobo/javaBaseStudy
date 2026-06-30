package project02.bean;
/**
* @Description: Customer 为实体对象，用来封装客户信息
* @Author: bo.yang
* @Date:  2022/12/3 14:56
* @Param:
* @return: 
*/

public class Customer {
    private String name; // 客户姓名
    private char gender; // 性别
    int age; // 年龄
    String phone; // 手机号
    String email; // 邮箱

    public Customer() {
    }

    public Customer(String name) {
        this.name = name;
    }

    public Customer(String name, char gender, int age, String phone, String email) {
        this(name);
        this.gender = gender;
        this.age = age;
        this.phone = phone;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public char getGender() {
        return gender;
    }

    public void setGender(char gender) {
        this.gender = gender;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
