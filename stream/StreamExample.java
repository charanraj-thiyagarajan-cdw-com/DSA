package stream;

import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamExample {
        public static void main(String[] args) {
                // predicate
                System.out.println("=== Predicate ===");
                Predicate<Integer> isEven = i -> i % 2 == 0;
                System.out.println(isEven.test(4));
                System.out.println();

                // optional
                System.out.println("=== Optional ===");
                Optional<String> opt1 = Optional.of("Hello");
                Optional<String> opt2 = Optional.ofNullable(null);
                Optional<String> opt3 = Optional.empty();

                System.out.println(opt1.isPresent());
                System.out.println(opt2.orElse("Default"));
                opt1.ifPresent(System.out::println);
                System.out.println(opt3.isPresent());
                System.out.println();

                // traditional loop
                System.out.println("=== Traditional Loop ===");
                List<Integer> values = Arrays.asList(1, 2, 3);
                for (int i = 0; i < values.size(); i++) {
                        System.out.println(values.get(i));
                }
                for (int i : values) {
                        System.out.println(i);
                }
                System.out.println();

                // for each loop
                System.out.println("=== ForEach Loop ===");
                values.forEach(i -> System.out.println(i));
                values.forEach(System.out::println);
                System.out.println();

                // collection declaration
                List<String> items = Arrays.asList("apple", "banana", "orange", "apple");

                // filter
                System.out.println("=== Filter ===");
                items
                                .stream()
                                .filter(i -> i.startsWith("a")) // [apple,apple]
                                .forEach(System.out::println);
                System.out.println();

                // map
                System.out.println("=== Map ===");
                items
                                .stream()
                                .map(String::toUpperCase)
                                .forEach(System.out::println);
                System.out.println();

                // findfirst
                System.out.println("=== FindFirst ===");
                Optional<String> first = items.stream().findFirst();
                first.ifPresent(System.out::println);
                System.out.println();

                // findany
                System.out.println("=== FindAny ===");
                Optional<String> any = items.parallelStream().findAny();
                any.ifPresent(System.out::println);
                System.out.println();

                // count
                System.out.println("=== Count ===");
                long count = items.stream().count();
                System.out.println(count);
                System.out.println();

                // distinct
                System.out.println("=== Distinct ===");
                items.stream().distinct().forEach(System.out::println);
                System.out.println();

                // limit
                System.out.println("=== Limit ===");
                items.stream().limit(2).forEach(System.out::println);
                System.out.println();

                // sorted
                System.out.println("=== Sorted ===");
                items.stream().sorted().forEach(System.out::println);
                System.out.println();

                // combined examples
                System.out.println("=== Combined Examples ===");
                List<String> names = List.of("alice", "bob", "alex", "adam", "carol");

                List<String> result = names.stream()
                                .filter(name -> name.startsWith("a")) // ["alice", "alex", "adam"]
                                .map(String::toUpperCase) // ["ALICE", "ALEX", "ADAM"]
                                .sorted() // ["ADAM", "ALEX", "ALICE"]
                                .collect(Collectors.toList());

                System.out.println(result); // [ADAM, ALEX, ALICE]
                System.out.println();

                List<Integer> numbers = List.of(1, 2, 2, 3, 4, 4, 5);

                long evenSquares = numbers.stream()
                                .distinct() // [1, 2, 3, 4, 5]
                                .map(n -> n * n) // [1, 4, 9, 16, 25]
                                .filter(n -> n % 2 == 0) // [4, 16]
                                .count(); // 2

                System.out.println(evenSquares); // 2
                System.out.println();

                List<List<String>> nested = List.of(
                                List.of("apple", "banana"),
                                List.of("cherry"),
                                List.of("apricot", "blueberry"));

                List<String> flatFiltered = nested.stream()
                                .flatMap(List::stream) // ["apple", "banana", "cherry", "apricot", "blueberry"]
                                .filter(s -> s.startsWith("a")) // ["apple", "apricot"]
                                .collect(Collectors.toList());

                System.out.println(flatFiltered); // [apple, apricot]
                System.out.println();

                List<String> names2 = List.of("Tom", "Jerry", "Spike");

                List<String> processed = names2.stream()
                                .peek(n -> System.out.println("Original: " + n))
                                .map(String::toLowerCase)
                                .peek(n -> System.out.println("Lowercased: " + n))
                                .collect(Collectors.toList());

                System.out.println(processed); // [tom, jerry, spike]
                System.out.println();

                // collectors
                System.out.println("=== Collectors ===");
                Map<Integer, List<String>> grouped = Stream.of("apple", "banana", "cherry", "apple", "date")
                                .collect(Collectors.groupingBy(String::length)); // No downstream
                System.out.println(grouped);
                System.out.println();
                Map<Integer, Long> groupedToSet = Stream.of("apple", "banana", "cherry", "apple", "date")
                                .collect(Collectors.groupingBy(
                                                String::length,
                                                Collectors.counting() // <- Downstream collector
                                ));
                System.out.println(groupedToSet);
                System.out.println();
                Map<Boolean, Long> countPartition = Stream.of("a", "bb", "ccc", "dddd")
                                .collect(Collectors.partitioningBy(
                                                s -> s.length() > 2,
                                                Collectors.counting() // <- Downstream collector
                                ));
                System.out.println(countPartition);
                System.out.println();
                Map<Integer, List<Character>> mappedChars = Stream.of("apple", "banana", "cherry")
                                .collect(Collectors.groupingBy(
                                                String::length,
                                                Collectors.mapping(
                                                                s -> s.charAt(0),
                                                                Collectors.toList() // <- downstream for mapping
                                                )));
                System.out.println(mappedChars);
                System.out.println();
        }
}
