import java.util.function.Consumer;

public class Consumerprac {
    public static void main(String[] args)
    {


        Consumer<student> display=s->{
            System.out.println("name"+ s.name);
            System.out.println("age"+ s.age);
        };

        student stu=new student("lavish",22);
       display.accept(stu);

    }


}
class student{
    String name;
    int age;

    public student(String name, int age) {
        this.name = name;
        this.age = age;
    }
}
