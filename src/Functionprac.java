import java.util.function.Function;

public class Functionprac {
    public static void main(String[] args){
        Function<Integer,Integer> square=n->n*n;

        System.out.println(square.apply(10));

        Function<Integer,Integer> multiply=n->n*2;

        Function<Integer,Integer> add=n->n+10;

        Function<Integer,Integer> res=multiply.andThen(add);

        System.out.println(res.apply(5));
    }
}
