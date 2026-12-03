
import java.util.Arrays;
import java.util.stream.Collectors;

public class Stream4 {
    public static void main(String[] args) {
        // reverse each word in a sentence
        String input = "hello world";
        String reverseString = Arrays.stream(input.trim().split("\\s+"))
                .map(w -> new StringBuilder(w).reverse().toString())
                .collect(Collectors.joining(" "));
        System.out.println(reverseString);
    }
}
