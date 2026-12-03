
import java.util.Comparator;
import java.util.stream.Stream;

public class Stream6 {
    public static void main(String[] args) {
        String longestString = Stream.of("a", "abc", "ab")
                .max(Comparator.comparingInt(String::length))
                .get();
        System.out.println(longestString);
    }
}
