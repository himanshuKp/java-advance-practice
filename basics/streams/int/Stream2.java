
import java.util.List;
import java.util.stream.Stream;

public class Stream2 {
    public static void main(String[] args) {
        // remove duplicates
        List<Integer> uniqueInt = Stream.of(1,2,3,3,3,4,5,6)
        .distinct().toList();
        System.out.println(uniqueInt); 
    }
}
