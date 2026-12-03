
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Stream5 {
    public static void main(String[] args) {

        String input = "hello world";
        // without stream
        String reverse1 = new StringBuilder(input).reverse().toString();
        System.out.println(reverse1);

        // with stream
        String reverse2 = IntStream.range(0, input.length())
                .mapToObj(c -> String.valueOf(input.charAt(input.length() - 1 - c)))
                .collect(Collectors.joining());
        System.out.println(reverse2);
    }
}
