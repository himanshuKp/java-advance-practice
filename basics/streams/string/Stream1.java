
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Stream1 {
    public static void main(String[] args) {
        // count occurence of each character
        String input = "banana";
        Map<Character, Long> findOccurence = input.chars()
        .mapToObj(c -> (char)c)
        .collect(Collectors.groupingBy(
            Function.identity(),
            LinkedHashMap::new,
            Collectors.counting()
        ));
        System.out.println(findOccurence);
    }
}
