
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Stream2 {
    public static void main(String[] args) {
        // first non repeating character
        String input = "swiss";
        Character nonRepetitivCharacter = input.toLowerCase().chars()
                                .mapToObj(c -> (char)c)
                                .collect(Collectors.groupingBy(
                                    Function.identity(),
                                    LinkedHashMap::new,
                                    Collectors.counting()
                                ))
                                .entrySet().stream()
                                .filter(e -> e.getValue() == 1)
                                .map(Map.Entry::getKey)
                                .findFirst()
                                .orElse(null);
        System.out.println(nonRepetitivCharacter);
    }
}
