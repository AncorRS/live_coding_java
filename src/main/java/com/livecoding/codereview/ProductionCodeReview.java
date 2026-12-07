
package com.livecoding.codereview;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ProductionCodeReview {

    public record Order(Long id, boolean cancelled) {
    }

    public record Transaction(Long id, String status) {
    }

    //FORMA INCORRECTA
    // Exercise 1: Remove cancelled orders
    public List<Order> removeCancelledOrders(List<Order> orders) {
        for (int i = 0; i < orders.size(); i++) {
            if (orders.get(i).cancelled()) {
                orders.remove(i);
            }
        }
        return orders;
    }

    //FORMA CORRECTA CON STREAMS
    public List<Order> removeCancelledOrders1(List<Order> orders) {
        // Create a Stream from the original list
        return orders.stream()
                // Keep only orders that are not cancelled
                .filter(order -> !order.cancelled())
                // Collect the remaining orders into a new List
                .toList();
    }

    //FORMA INCORRECTA
    public List<Order> removeCancelledOrders2(List<Order> orders) {
        for (Order order : orders) {
            if (order.cancelled()) {
                orders.remove(order);
            }
        }
        return orders;
    }

    //FORMA CORRECTA CON forEach
    public List<Order> removeCancelledOrders3(List<Order> orders) {
        // Create a separate list for active orders
        List<Order> activeOrders = new ArrayList<>();
        // Iterate through the original orders
        for (Order order : orders) {
            // Add only orders that are not cancelled
            if (!order.cancelled()) {
                activeOrders.add(order);
            }
        }
        // Return the new list without modifying the original
        return activeOrders;
    }


    //FORMA INCORRECTA
    // Exercise 2: Build a product availability report
    public String buildAvailabilityReport(Map<String, Integer> stock) {
        StringBuilder report = new StringBuilder();
        for (Map.Entry<String, Integer> entry : stock.entrySet()) {
            String product = entry.getKey();
            int quantity = entry.getValue();

            if (quantity >= 0) {
                report.append(product)
                        .append(": AVAILABLE\n");
            }

            if (quantity <= 0) {
                report.append(product)
                        .append(": UNAVAILABLE\n");
            }
        }
        return report.toString();
    }

    //FORMA CORRECTA
    // Exercise 2: Build a product availability report
    public String buildAvailabilityReport2(Map<String, Integer> stock) {
        StringBuilder report = new StringBuilder();
        for (Map.Entry<String, Integer> entry : stock.entrySet()) {
            String product = entry.getKey();
            int quantity = entry.getValue();

            if (quantity >= 0) {
                report.append(product)
                        .append(": AVAILABLE\n");
            }else{
                report.append(product)
                        .append(": UNAVAILABLE\n");
            }
        }
        return report.toString();
    }

    //INCORRECTO, HAY QUE GUARDAR EN VARIABLE
    // Exercise 3: Normalize a customer name
    public String normalizeCustomerName(String name) {
        name.trim();
        return name;
    }

    //CORRECTO
    // Exercise 3: Normalize a customer name
    public String normalizeCustomerName1(String name) {
        name.trim();
        return name;
    }

    //INCORRECTO, NO USAR == PARA STRINGS
    // Exercise 4: Count completed transactions
    public long countCompletedTransactions(
            List<Transaction> transactions) {

        long count = 0;
        for (Transaction transaction : transactions) {
            if (transaction.status() == "COMPLETED") {
                count++;
            }
        }
        return count;
    }

    //CORRECTO, USAR equals() PARA STRINGS
    // Exercise 4: Count completed transactions
    public long countCompletedTransactions2(
            List<Transaction> transactions) {

        long count = 0;
        for (Transaction transaction : transactions) {
            if (transaction.status().equals("COMPLETED")) {
                count++;
            }
        }
        return count;
    }

    //INCORRECTO, HAY QUE USAR compareTo
    // Exercise 5: Check whether a balance equals its limit
    public boolean hasReachedLimit(
            BigDecimal balance, BigDecimal limit) {

        return balance.equals(limit);
    }

    //CORRECTO,
    // Exercise 5: Check whether a balance equals its limit
    public boolean hasReachedLimit2(BigDecimal balance, BigDecimal limit) {

        // Check whether the balance has reached or exceeded the limit
        if (balance.compareTo(limit) >= 0) {
            return true;
        } else {
            return false;
        }
    }

//INCORRECTO
    // Exercise 6: Calculate the total balance
// Expected: Return the sum of all balances.
    public BigDecimal calculateTotalBalance(List<BigDecimal> balances) {

        BigDecimal total = BigDecimal.ZERO;

        for (BigDecimal balance : balances) {
            total.add(balance);
        }

        return total;
    }

//CORRECTO
    // Exercise 6: Calculate the total balance
// Expected: Return the sum of all balances.
    public BigDecimal calculateTotalBalance2(List<BigDecimal> balances) {

        BigDecimal total = BigDecimal.ZERO;

        for (BigDecimal balance : balances) {
            total = total.add(balance);
        }

        return total;
    }

//INCORRECTO
    // Exercise 7: Find an order by ID
// Expected: Return the matching order, or null if not found.
    public Order findOrderById(List<Order> orders, Long targetId) {

        for (Order order : orders) {

            if (order.id() == targetId) {
                return order;
            }
        }

        return null;
    }

    //CORRECTO PUEDES USAR compareTo O equals
    // Exercise 7: Find an order by ID
// Expected: Return the matching order, or null if not found.
    public Order findOrderById2(List<Order> orders, Long targetId) {

        for (Order order : orders) {

            //OJO tambien puedes usar "order.id().equals(targetId)"
            if (order.id().compareTo(targetId) == 0) {
                return order;
            }
        }

        return null;
    }


    // Exercise 8: Find the first non-cancelled order
// Expected: Return the first non-cancelled order.
// Return null if no matching order exists.
    public Order findFirstActiveOrder(List<Order> orders) {

        return orders.stream()
                .filter(order -> !order.cancelled())
                .findFirst()
                .get();
    }

    // Exercise 8: Find the first non-cancelled order
// Expected: Return the first non-cancelled order.
// Return null if no matching order exists.
    public Order findFirstActiveOrder2(List<Order> orders) {

        return orders.stream()
                .filter(order -> !order.cancelled())
                .findFirst()
                .orElse(null);
    }


    // Exercise 9: Build an order status message
// Expected: Return "Order unavailable" if the order is null.
// Otherwise, indicate whether the order is active or cancelled.
    public String buildOrderStatus(Order order) {

        if (order != null || !order.cancelled()) {
            return "Order " + order.id() + " is active";
        }

        return "Order unavailable";
    }


    // Exercise 10: Paginate bank transactions
// Expected: Return the requested page of transactions.
// Page numbering starts at 0.
// Return an empty list if the page is beyond the available data.
// Assume page >= 0 and size > 0.
    public List<Transaction> getTransactionPage(
            List<Transaction> transactions, int page, int size) {

        int fromIndex = page * size;
        int toIndex = (page + 1) * size;

        return transactions.subList(fromIndex, toIndex);
    }


}
