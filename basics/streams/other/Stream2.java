import java.util.List;

public class Stream2 {
    public static void main(String[] args) {
        List<String> names = List.of("aarav", "ananya", "aarav", "rohan", "kabir", "meera");

        // collect(Collector) / toList()
        // In Java 16+, .toList() is a concise shortcut for a List.
        // List<String> filteredNames = names.stream()
        // .filter(name -> name.startsWith("a"))
        // .toList();

        // System.out.println(filteredNames); // Output: [aarav, ananya, aarav]

        // reduce(identity, BinaryOperator)
        // Combines all elements into a single value using an associative accumulation
        // function.
        // String concatenatedNames = names.stream()
        // .distinct()
        // .reduce("", (acc, name) -> acc.isEmpty() ? name : acc + ", " + name);
        // System.out.println(concatenatedNames); // Output: aarav, ananya, rohan,
        // kabir, meera

        // A Better Alternative
        // In production Java code, prefer Collectors.joining(", ") over reduce for
        // string concatenation:
        // String concatenatedNames = names.stream()
        // .distinct()
        // .collect(Collectors.joining(", "));
        // System.out.println(concatenatedNames); // Output: aarav, ananya, rohan,
        // kabir, meera
        // Using + inside reduce creates a new String object on every iteration
        // ($O(n^2)$ time complexity
        // for large lists), whereas Collectors.joining uses a StringBuilder under the
        // hood and is both faster and easier to read.

        // count()
        // Returns the number of elements in the stream as a long.

        // long longNameCount = names.stream()
        // .filter(name -> name.length() > 5)
        // .count();
        // System.out.println(longNameCount); // Output: 1

        // findFirst()
        // returns an optional with the first element in encounter order,
        // or an empty optional if the stream is empty.

        // String firstNameStartingWithA = names.stream()
        // .filter(name -> name.length() > 5)
        // .findFirst()
        // .orElse("No such name found");
        // System.out.println(firstNameStartingWithA);

        // findAny()
        // returns an optional with any element in the stream, or an empty optional if
        // the stream is empty.
        // it will return the first element in encounter order if the stream is
        // sequential,
        // but may return any element if the stream is parallel.

        // String anyNameStartingWithA = names.stream()
        // .filter(name -> name.length() > 4)
        // .findAny()
        // .orElse("No such name found");
        // System.out.println(anyNameStartingWithA);

        // anyMatch(Predicate)
        // returns true if any elements of the stream match the provided predicate.
        // boolean anyNameStartingWithA = names.stream()
        // .anyMatch(name -> name.length() > 6);
        // System.out.println(anyNameStartingWithA); // Output: false

        // allMatch(Predicate)
        // returns true if all elements of the stream match the provided predicate.
        // boolean allNamesStartingWithA = names.stream()
        // .allMatch(name -> name.length() > 4);
        // System.out.println(allNamesStartingWithA); // Output: true

        // min(Comparator) / max(Comparator)
        // returns the minimum / maximum element of the stream according to the provided
        // comparator.
        // String minName = names.stream()
        // .min(Comparator.comparingInt(String::length))
        // .orElse("No names found");
        // System.out.println(minName);

        // String maxName = names.stream()
        // .max(Comparator.comparingInt(String::length))
        // .orElse("No names found");
        // System.out.println(maxName);

    }
}