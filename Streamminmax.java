import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Streamminmax {
    public static void main(String[] args){
        List<Integer> list = Arrays.asList(23,12,6,64,89,34);
        Optional<Integer> result = list.stream().min((a,b)-> a-b);
        result.ifPresent(System.out::println);
    }
}
