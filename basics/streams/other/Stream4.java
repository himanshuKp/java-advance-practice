import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Stream4 {
    public static void main(String[] args) {
        // Given a string like "swiss", return the first non-repeating character using

        String input = "tweleve";
        Character firstNonRepetitiveChar = input.chars()
                .mapToObj((c -> (char) c))
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        LinkedHashMap::new,
                        Collectors.counting()))
                .entrySet().stream()
                .filter(e -> e.getValue() == 1L)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);
        System.out.println(firstNonRepetitiveChar);
    }
}
