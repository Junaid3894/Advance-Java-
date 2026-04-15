import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Maxmin06 {
    public static void main(String[] args){
        List<Integer> list = Arrays.asList(12,5,8,20,30,5,8);
        Optional<Integer> result = list.stream().
                sorted().
                skip(1).
                findFirst();
        result.ifPresent(System.out::println);
    }
}
