package com.livecoding.codereview;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import com.livecoding.codereview.ProductionCodeReview.Order;
import com.livecoding.codereview.ProductionCodeReview.Transaction;

@DisplayName("Production code review exercises 6 to 10")
class ProductionCodeReviewTest {

    private ProductionCodeReview codeReview;

    @BeforeEach
    void setUp() {
        codeReview = new ProductionCodeReview();
    }

    @Nested
    @DisplayName("Exercise 6 - calculateTotalBalance")
    class CalculateTotalBalanceTests {

        @ParameterizedTest(name = "{0}")
        @MethodSource("balanceCases")
        @DisplayName("returns the exact total balance")
        void returnsExactTotalBalance(
                String scenario, List<BigDecimal> balances, BigDecimal expected) {
            assertEquals(expected, codeReview.calculateTotalBalance(balances));
        }

        static Stream<Arguments> balanceCases() {
            return Stream.of(
                    Arguments.of(
                            "adds several amounts",
                            List.of(
                                    new BigDecimal("125.50"),
                                    new BigDecimal("74.25"),
                                    new BigDecimal("0.25")),
                            new BigDecimal("200.00")),
                    Arguments.of(
                            "returns zero for an empty list",
                            List.of(),
                            BigDecimal.ZERO),
                    Arguments.of(
                            "supports negative values",
                            List.of(
                                    new BigDecimal("100.00"),
                                    new BigDecimal("-35.75"),
                                    new BigDecimal("-14.25")),
                            new BigDecimal("50.00")),
                    Arguments.of(
                            "preserves decimal precision",
                            List.of(
                                    new BigDecimal("0.10"),
                                    new BigDecimal("0.20"),
                                    new BigDecimal("0.30")),
                            new BigDecimal("0.60")),
                    Arguments.of(
                            "returns a single amount",
                            List.of(new BigDecimal("9876.54321")),
                            new BigDecimal("9876.54321")));
        }
    }

    @Nested
    @DisplayName("Exercise 6 - calculateTotalBalance2")
    class CalculateTotalBalance2Tests {

        @ParameterizedTest(name = "{0}")
        @MethodSource("balanceCases")
        @DisplayName("returns the exact total balance")
        void returnsExactTotalBalance(
                String scenario, List<BigDecimal> balances, BigDecimal expected) {
            assertEquals(expected, codeReview.calculateTotalBalance2(balances));
        }

        static Stream<Arguments> balanceCases() {
            return CalculateTotalBalanceTests.balanceCases();
        }
    }

    @Nested
    @DisplayName("Exercise 7 - findOrderById")
    class FindOrderByIdTests {

        @Test
        @DisplayName("finds an existing order")
        void findsExistingOrder() {
            Order expected = new Order(2L, false);
            List<Order> orders = List.of(
                    new Order(1L, false),
                    expected,
                    new Order(3L, true));

            assertEquals(expected, codeReview.findOrderById(orders, expected.id()));
        }

        @Test
        @DisplayName("returns null when the order does not exist")
        void returnsNullWhenOrderDoesNotExist() {
            List<Order> orders = List.of(new Order(1L, false), new Order(2L, true));

            assertNull(codeReview.findOrderById(orders, 99L));
        }

        @Test
        @DisplayName("returns null for an empty list")
        void returnsNullForEmptyList() {
            assertNull(codeReview.findOrderById(List.of(), 1L));
        }

        @Test
        @DisplayName("finds an order whose identifier is greater than 127")
        void findsOrderWithIdentifierGreaterThan127() {
            Order expected = new Order(Long.valueOf(1_000L), false);

            assertEquals(
                    expected,
                    codeReview.findOrderById(
                            List.of(new Order(500L, false), expected),
                            Long.valueOf(1_000L)));
        }

        @Test
        @DisplayName("compares identifiers by value")
        @SuppressWarnings("removal")
        void comparesIdentifiersByValue() {
            Long orderId = Long.valueOf(2_000L);
            Long equalValueInDifferentInstance = new Long(2_000L);
            Order expected = new Order(orderId, false);

            assertEquals(
                    expected,
                    codeReview.findOrderById(
                            List.of(new Order(1L, false), expected),
                            equalValueInDifferentInstance));
        }
    }

    @Nested
    @DisplayName("Exercise 8 - findFirstActiveOrder")
    class FindFirstActiveOrderTests {

        @Test
        @DisplayName("returns the first non-cancelled order")
        void returnsFirstNonCancelledOrder() {
            Order expected = new Order(2L, false);
            List<Order> orders = List.of(
                    new Order(1L, true),
                    expected,
                    new Order(3L, false));

            assertEquals(expected, codeReview.findFirstActiveOrder(orders));
        }

        @Test
        @DisplayName("ignores cancelled orders")
        void ignoresCancelledOrders() {
            Order expected = new Order(3L, false);
            List<Order> orders = List.of(
                    new Order(1L, true),
                    new Order(2L, true),
                    expected);

            assertEquals(expected, codeReview.findFirstActiveOrder(orders));
        }

        @Test
        @DisplayName("returns null when every order is cancelled")
        void returnsNullWhenEveryOrderIsCancelled() {
            List<Order> orders = List.of(
                    new Order(1L, true),
                    new Order(2L, true));

            assertNull(codeReview.findFirstActiveOrder(orders));
        }

        @Test
        @DisplayName("returns null for an empty list")
        void returnsNullForEmptyList() {
            assertNull(codeReview.findFirstActiveOrder(List.of()));
        }
    }

    @Nested
    @DisplayName("Exercise 9 - buildOrderStatus")
    class BuildOrderStatusTests {

        @Test
        @DisplayName("returns the active order message")
        void returnsActiveOrderMessage() {
            assertEquals(
                    "Order 42 is active",
                    codeReview.buildOrderStatus(new Order(42L, false)));
        }

        @Test
        @DisplayName("returns the cancelled order message")
        void returnsCancelledOrderMessage() {
            assertEquals(
                    "Order 42 is cancelled",
                    codeReview.buildOrderStatus(new Order(42L, true)));
        }

        @Test
        @DisplayName("returns unavailable when the order is null")
        void returnsUnavailableWhenOrderIsNull() {
            assertEquals("Order unavailable", codeReview.buildOrderStatus(null));
        }
    }

    @Nested
    @DisplayName("Exercise 10 - getTransactionPage")
    class GetTransactionPageTests {

        private List<Transaction> transactions;

        @BeforeEach
        void setUpTransactions() {
            transactions = new ArrayList<>(List.of(
                    new Transaction(1L, "COMPLETED"),
                    new Transaction(2L, "PENDING"),
                    new Transaction(3L, "FAILED"),
                    new Transaction(4L, "COMPLETED"),
                    new Transaction(5L, "PENDING")));
        }

        @Test
        @DisplayName("returns the first page")
        void returnsFirstPage() {
            assertEquals(
                    transactions.subList(0, 2),
                    codeReview.getTransactionPage(transactions, 0, 2));
        }

        @Test
        @DisplayName("returns an intermediate page")
        void returnsIntermediatePage() {
            assertEquals(
                    transactions.subList(2, 4),
                    codeReview.getTransactionPage(transactions, 1, 2));
        }

        @Test
        @DisplayName("returns a shorter last page")
        void returnsShorterLastPage() {
            assertEquals(
                    List.of(transactions.get(4)),
                    codeReview.getTransactionPage(transactions, 2, 2));
        }

        @Test
        @DisplayName("returns an empty list when the page is out of range")
        void returnsEmptyListWhenPageIsOutOfRange() {
            assertEquals(List.of(), codeReview.getTransactionPage(transactions, 3, 2));
        }

        @Test
        @DisplayName("does not modify the original list")
        void doesNotModifyOriginalList() {
            List<Transaction> snapshot = List.copyOf(transactions);

            codeReview.getTransactionPage(transactions, 1, 2);

            assertEquals(snapshot, transactions);
        }

        @Test
        @DisplayName("uses zero-based page numbering")
        void usesZeroBasedPageNumbering() {
            assertAll(
                    () -> assertEquals(
                            List.of(transactions.get(0)),
                            codeReview.getTransactionPage(transactions, 0, 1)),
                    () -> assertEquals(
                            List.of(transactions.get(1)),
                            codeReview.getTransactionPage(transactions, 1, 1)));
        }
    }
}
