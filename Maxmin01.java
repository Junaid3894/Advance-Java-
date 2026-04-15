import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Maxmin01 {
    public static void mian(String[]args){
        List<Integer> list= Arrays.asList(10,20,5,40,15);
        Optional<Integer> result = list.stream().min((a,b)-> a-b);
        result.ifPresent(System.out::println);
    }
}
