package com.livecoding.collections;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;

@DisplayName("Generic list operations")
class ListOperationsTest {

    private ListOperations listOperations;

    @BeforeEach
    void setUp() {
        listOperations = new ListOperationsImpl();
    }

    @Nested
    @DisplayName("removeDuplicates")
    class RemoveDuplicatesTests {

        @ParameterizedTest(name = "{0}")
        @MethodSource("removeDuplicatesCases")
        @DisplayName("removes duplicates while preserving first appearance order")
        void removesDuplicatesKeepingFirstAppearanceOrder(
                String scenario, List<?> input, List<?> expected) {
            assertEquals(expected, listOperations.removeDuplicates(input));
        }

        static Stream<Arguments> removeDuplicatesCases() {
            return Stream.of(
                    Arguments.of("empty list", List.of(), List.of()),
                    Arguments.of("single element", List.of(7), List.of(7)),
                    Arguments.of("no duplicates", List.of(3, 1, 2), List.of(3, 1, 2)),
                    Arguments.of("all elements repeated", List.of(5, 5, 5, 5), List.of(5)),
                    Arguments.of("non-consecutive negative values",
                            List.of(-2, 4, -2, -1, 4), List.of(-2, 4, -1)),
                    Arguments.of("strings",
                            List.of("java", "maven", "java", "junit", "maven"),
                            List.of("java", "maven", "junit")));
        }

        @Test
        @DisplayName("does not modify the original list")
        void doesNotModifyOriginalList() {
            List<Integer> original = new ArrayList<>(List.of(2, 1, 2, 3, 1));
            List<Integer> snapshot = List.copyOf(original);

            List<Integer> result = listOperations.removeDuplicates(original);

            assertAll(
                    () -> assertEquals(List.of(2, 1, 3), result),
                    () -> assertEquals(snapshot, original),
                    () -> assertTrue(result.stream().distinct().count() == result.size()));
        }

        @Test
        @DisplayName("uses object equality when working with records")
        void worksWithBooksThatAreDifferentInstancesButEqual() {
            Book cleanCode = new Book(1L, "Clean Code");
            Book anotherCleanCode = new Book(1L, "Clean Code");
            Book effectiveJava = new Book(2L, "Effective Java");

            List<Book> result = listOperations.removeDuplicates(
                    List.of(cleanCode, effectiveJava, anotherCleanCode));

            assertAll(
                    () -> assertEquals(List.of(cleanCode, effectiveJava), result),
                    () -> assertEquals(2, result.size()),
                    () -> assertFalse(result.isEmpty()));
        }
    }

    @Nested
    @DisplayName("countOccurrences")
    class CountOccurrencesTests {

        @ParameterizedTest(name = "the value {0} appears {1} times")
        @CsvSource({
                "7, 1",
                "7, 3",
                "-4, 4"
        })
        @DisplayName("counts lists containing a single repeated number")
        void countsListsContainingOneRepeatedValue(int value, int repetitions) {
            List<Integer> input = Collections.nCopies(repetitions, value);

            assertEquals(Map.of(value, repetitions), listOperations.countOccurrences(input));
        }

        @ParameterizedTest(name = "{0}")
        @MethodSource("occurrenceCases")
        @DisplayName("calculates frequencies for various scenarios")
        void countsEveryOccurrence(String scenario, List<?> input, Map<?, Integer> expected) {
            assertEquals(expected, listOperations.countOccurrences(input));
        }

        static Stream<Arguments> occurrenceCases() {
            return Stream.of(
                    Arguments.of("empty list", List.of(), Map.of()),
                    Arguments.of("single string", List.of("java"), Map.of("java", 1)),
                    Arguments.of("strings with no duplicates",
                            List.of("java", "junit", "maven"),
                            Map.of("java", 1, "junit", 1, "maven", 1)),
                    Arguments.of("non-consecutive negative integers",
                            List.of(-1, 2, -1, 2, -1),
                            Map.of(-1, 3, 2, 2)));
        }

        @Test
        @DisplayName("does not modify the original list")
        void doesNotModifyOriginalList() {
            List<String> original = new ArrayList<>(List.of("a", "b", "a"));
            List<String> snapshot = List.copyOf(original);

            assertAll(
                    () -> assertEquals(
                            Map.of("a", 2, "b", 1),
                            listOperations.countOccurrences(original)),
                    () -> assertEquals(snapshot, original));
        }

        @Test
        @DisplayName("counts equal records even when they are different instances")
        void worksWithBooksThatAreDifferentInstancesButEqual() {
            Book first = new Book(1L, "Domain-Driven Design");
            Book equalButDifferent = new Book(1L, "Domain-Driven Design");
            Book second = new Book(2L, "Refactoring");

            Map<Book, Integer> result = listOperations.countOccurrences(
                    List.of(first, second, equalButDifferent));

            assertAll(
                    () -> assertEquals(Map.of(first, 2, second, 1), result),
                    () -> assertEquals(2, result.get(first)));
        }
    }

    @Nested
    @DisplayName("findDuplicates")
    class FindDuplicatesTests {

        @ParameterizedTest(name = "{0}")
        @MethodSource("duplicateCases")
        @DisplayName("returns each duplicate once and in appearance order")
        void findsEachDuplicateOnceInAppearanceOrder(
                String scenario, List<?> input, List<?> expected) {
            List<?> result = listOperations.findDuplicates(input);

            assertAll(
                    () -> assertEquals(expected, result),
                    () -> assertEquals(expected.isEmpty(), result.isEmpty()));
        }

        static Stream<Arguments> duplicateCases() {
            return Stream.of(
                    Arguments.of("empty list", List.of(), List.of()),
                    Arguments.of("single element", List.of("java"), List.of()),
                    Arguments.of("no duplicates", List.of(1, -1, 2), List.of()),
                    Arguments.of("all elements equal", List.of(9, 9, 9), List.of(9)),
                    Arguments.of("non-consecutive negative duplicates",
                            List.of(-1, 2, 3, -1, 2, 4, 3),
                            List.of(-1, 2, 3)),
                    Arguments.of("strings",
                            List.of("java", "maven", "java", "junit", "maven"),
                            List.of("java", "maven")));
        }

        @Test
        @DisplayName("does not modify the original list")
        void doesNotModifyOriginalList() {
            List<Integer> original = new ArrayList<>(List.of(3, 1, 3, 2, 1));
            List<Integer> snapshot = List.copyOf(original);

            assertAll(
                    () -> assertEquals(List.of(3, 1), listOperations.findDuplicates(original)),
                    () -> assertEquals(snapshot, original));
        }

        @Test
        @DisplayName("detects equal records even when they are different instances")
        void worksWithBooksThatAreDifferentInstancesButEqual() {
            Book first = new Book(1L, "Test Driven Development");
            Book equalButDifferent = new Book(1L, "Test Driven Development");
            Book unique = new Book(2L, "Working Effectively with Legacy Code");

            List<Book> result = listOperations.findDuplicates(
                    List.of(first, unique, equalButDifferent));

            assertAll(
                    () -> assertEquals(List.of(first), result),
                    () -> assertTrue(result.contains(equalButDifferent)),
                    () -> assertFalse(result.contains(unique)));
        }
    }

    record Book(Long id, String title) {
    }
}
