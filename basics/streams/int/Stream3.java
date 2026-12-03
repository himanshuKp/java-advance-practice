
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Stream3 {

    public static void main(String[] args) {
        List<Integer> input = List.of(1, 2, 2, 3, 3, 4, 5);
        Set<Integer> seen = new HashSet<>();
        Set<Integer> dup = input.stream()
                .filter(n -> !seen.add(n))
                .collect(Collectors.toSet());
        System.out.println(dup);
    }
}
