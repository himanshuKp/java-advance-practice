
import java.util.Comparator;
import java.util.List;

public class Stream5 {

    public static void main(String[] args) {
        List<Integer> originalList = List.of(1, 2, 3, 8, 3, 4, 0, 22, 1);

        int secondLargest = originalList.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .get();
        System.err.println(secondLargest);
    }
}
