import java.util.List;

public class Stream1 {
    public static void main(String[] args) {
        List<String> names = List.of("aarav", "ananya", "aarav", "rohan", "kabir", "meera");

        // filter
        // names.stream()
        // .filter(name -> name.startsWith("a"))
        // .forEach(System.out::println);

        // map(Function)
        // Transforms each element into another value or type.
        // names.stream()
        // .filter(name -> name.startsWith("a"))
        // .map(String::toUpperCase)
        // .forEach(System.out::println);

        // flatMap(Function)
        // flattens nested streams/collections into a single stream.
        // List<List<String>> teams = List.of(
        // List.of("Aarav", "Rohan"),
        // List.of("Ananya", "Meera"));

        // teams.stream()
        // .flatMap(List::stream)
        // .forEach(System.out::println);

        // distinct()
        // removes duplicate elements from the stream using equals() and hashCode()
        // methods.
        // names.stream()
        // .distinct()
        // .forEach(System.out::println);

        // sorted()
        // sorts the elements of the stream in natural order or using a custom
        // comparator.
        // names.stream()
        // .distinct()
        // .sorted()
        // .forEach(System.out::println);

        // peek(Consumer)
        // allows you to perform an action on each element of the stream without
        // modifying the stream.
        // useful for debugging or logging intermediate results.
        // names.stream()
        // .filter(name -> name.length() > 5)
        // .peek(name -> System.out.println("Filtered value: " + name))
        // .map(String::toUpperCase)
        // .peek(name -> System.out.println("Mapped value: " + name))
        // .forEach(System.out::println);

        // limit(long maxSize)
        // Truncates the stream to at most maxSize elements.
        // names.stream()
        // .filter(name -> name.length() > 5)
        // .limit(2)
        // .forEach(System.out::println);

        // skip(long n)
        // skips the first n elements of the stream and returns a new stream with the
        // remaining elements.
        // names.stream()
        // .skip(2)
        // .forEach(System.out::println);
    }
}