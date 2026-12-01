import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

public class doublesemicolonprac {




    public static void main(String[] args){
        Function<String,Integer> convert=Integer::parseInt;

        System.out.println(convert.apply("34"));

        List<String > names= Arrays.asList("lavish","rahul","harsh","abhi");

        names.sort(String::compareToIgnoreCase);
        System.out.println(names);
    }
}
