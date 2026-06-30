package day15.java;

public class Test {
    public static void main(String[] args) {
        MyStudent myStudent = new MyStudent("ameng");
        System.out.println(myStudent.getName());
    }
}

class MyPerson{
    private String name;

    public MyPerson() {
    }

    public MyPerson(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

class MyStudent extends MyPerson{

    public MyStudent(){

    }

    public MyStudent(String name){
        super(name);
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
