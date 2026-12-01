import java.time.LocalDateTime;
import java.util.Date;
import java.util.Random;
import java.util.function.Supplier;

public class SupplierPrac {
    public static void main(String[] args){
        Supplier<Integer> getrandom=()->new Random().nextInt(100);


        System.out.println(getrandom.get());

        Supplier<LocalDateTime> getDateANDTime=()->
            LocalDateTime.now();


        System.out.println(getDateANDTime.get());
    }


}
