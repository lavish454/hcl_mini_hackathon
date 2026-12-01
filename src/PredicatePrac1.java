import java.util.*;
import java.util.function.Predicate;

public class PredicatePrac1 {

    public static void main(String[] args){

        Predicate<Integer> iseven=n->n%2==0;

        System.out.println(iseven.test(10));


        Predicate<Integer> eligible=p->p>=60;

        System.out.println(eligible.test(75));
        System.out.println(eligible.test(55));



        Predicate<Integer> p1=n->n%2==0;
        Predicate<Integer> p2=n->n>=10;

        Predicate<Integer> res=p1.and(p2);

        System.out.println(res.test(40));
        System.out.println(res.test(8));

        Predicate<Integer> even=n->n%2==0;

        Predicate<Integer> odd=even.negate();
        System.out.println(odd.test(3));


        ArrayList<Integer> lt=new ArrayList<>(Arrays.asList(1,2,3,4,5,6,7,8,9));

        lt.stream().filter(even).forEach(System.out::println);

    }
}
