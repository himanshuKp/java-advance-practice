
import java.util.Arrays;
import java.util.stream.IntStream;

public class Stream1 {

    public static void main(String[] args) {
        int[] input = {1, 2, 3, 4, 5};
        int[] reverse = IntStream.range(0, input.length)
                .map(num -> input[input.length - 1 - num])
                .toArray();
        System.out.println(Arrays.toString(reverse));
    }
}
