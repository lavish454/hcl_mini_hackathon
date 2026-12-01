import java.util.ArrayList;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class LmadaFuncprac {

    public static void main(String[] args){

        ArrayList<Employee> emp = new ArrayList<>();

        emp.add(new Employee(101, "lavish", 35000));
        emp.add(new Employee(102, "abhi", 55000));
        emp.add(new Employee(103, "ram", 45000));
        emp.add(new Employee(104, "harsh", 30000));

        System.out.println("2.");
        Predicate<Employee> filltersal=e->e.salary>40000;
        emp.stream().filter(filltersal).map(e->e.name).forEach(System.out::println);



        System.out.println("3.");
        Function<String ,String> toUpperCase=name->name.toUpperCase();
        emp.stream().map(e->e.name).map(toUpperCase).forEach(System.out::println);






        System.out.println("4.");
        Consumer<Employee> dis = e -> System.out.println(
                e.id+" "+e.name+" "+e.salary);
        emp.stream().forEach(dis);



        System.out.println("5.");
        Supplier<String> defaulemp=()->"yashraj";
        System.out.println(defaulemp.get());


        System.out.println("6.");
        emp.stream().map(e -> e.name).forEach(System.out::println);




    }


}

class Employee{
    int id;
    String name;
    int  salary;


    public Employee(int id, String name, int salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;

    }


}
