package com.demo.assignment;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Amazon_E_Commerce {

	public static void main(String[] args) {
		



		List<Product> products = Arrays.asList(
                new Product("P1", "iPhone", "Electronics", 100000, 5, "TechWorld", 4.6),
                new Product("P2", "TV", "Electronics", 50000, 3, "TechWorld", 4.4),
                new Product("P3", "Nike Shoes", "Clothing", 5000, 50, "FashionHub", 3.2),
                new Product("P4", "Adidas T-Shirt", "Clothing", 1500, 100, "FashionHub", 4.1),
                new Product("P5", "Levis Jeans", "Clothing", 3000, 40, "FashionHub", 4.5),
                new Product("P6", "Jacket", "Clothing", 4500, 25, "FashionHub", 4.0),
                new Product("P7", "Book", "Books", 500, 200, "BookStore", 4.8)
        );

        List<Customer> customers = Arrays.asList(
                new Customer("C1", "Ram", "r@mail.com", "111", "Hyderabad", true, LocalDate.now().minusDays(100)),
                new Customer("C2", "Veer", "p@mail.com", "222", "Delhi", false, LocalDate.now().minusDays(50)),
                new Customer("C3", "Amar", "a@mail.com", "333", "Mumbai", false, LocalDate.now().minusDays(20)),
                new Customer("C4", "Sneha", "s@mail.com", "444", "Bangalore", true, LocalDate.now().minusDays(60)),
                new Customer("C5", "Kiran", "k@mail.com", "555", "Chennai", false, LocalDate.now().minusDays(10)),
                new Customer("C6", "Anju", "a2@mail.com", "666", "Hyderabad", false, LocalDate.now().minusDays(5))
        );

        List<Order> orders = Arrays.asList(

                new Order("O1", "C1", "P1", 1, 100000, LocalDateTime.now(), "DELIVERED", "CARD", "Hyderabad", true),
                new Order("O2", "C1", "P2", 1, 50000, LocalDateTime.now(), "PLACED", "UPI", "Hyderabad", true),
                new Order("O3", "C2", "P3", 2, 10000, LocalDateTime.now().minusDays(1), "DELIVERED", "COD", "Delhi", false),
                new Order("O4", "C2", "P4", 1, 1500, LocalDateTime.now(), "CANCELLED", "UPI", "Delhi", false),
                new Order("O5", "C3", "P7", 5, 2500, LocalDateTime.now(), "RETURNED", "CARD", "Mumbai", false),
                new Order("O6", "C4", "P5", 2, 6000, LocalDateTime.now(), "DELIVERED", "UPI", "Bangalore", true),
                new Order("O7", "C4", "P6", 1, 4500, LocalDateTime.now(), "DELIVERED", "CARD", "Bangalore", true),
                new Order("O8", "C5", "P3", 1, 5000, LocalDateTime.now(), "DELIVERED", "COD", "Chennai", false),
                new Order("O9", "C5", "P4", 2, 3000, LocalDateTime.now(), "PLACED", "UPI", "Chennai", false),
                new Order("O10", "C6", "P6", 1, 4500, LocalDateTime.now(), "DELIVERED", "WALLET", "Hyderabad", false),
                new Order("O11", "C6", "P5", 1, 3000, LocalDateTime.now(), "RETURNED", "UPI", "Hyderabad", false)
        );

        LocalDate today = LocalDate.now();

        long totalOrdersToday = orders.stream()
                .filter(o -> o.orderDate.toLocalDate().equals(today))
                .count();

        double totalRevenue = orders.stream()
                .filter(o -> o.status.equals("DELIVERED"))
                .mapToDouble(o -> o.orderAmount)
                .sum();

        long cancelledOrders = orders.stream()
                .filter(o -> o.status.equals("CANCELLED"))
                .count();

        double avgOrder = orders.stream()
                .mapToDouble(o -> o.orderAmount)
                .average().orElse(0);

        Map<String, Double> categoryRevenue = orders.stream()
                .filter(o -> o.status.equals("DELIVERED"))
                .collect(Collectors.groupingBy(
                        o -> products.stream().filter(p -> p.productId.equals(o.productId))
                                .findFirst().get().category,
                        Collectors.summingDouble(o -> o.orderAmount)
                ));

        Map<Boolean, Double> primeRevenue = orders.stream()
                .filter(o -> o.status.equals("DELIVERED"))
                .collect(Collectors.groupingBy(
                        o -> o.isPrime,
                        Collectors.summingDouble(o -> o.orderAmount)
                ));

        Map<String, Double> customerSpending = orders.stream()
                .collect(Collectors.groupingBy(
                        o -> o.customerId,
                        Collectors.summingDouble(o -> o.orderAmount)
                ));

        List<Map.Entry<String, Double>> topCustomers = customerSpending.entrySet()
                .stream().sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .limit(5).toList();

        Map<String, Integer> productSales = orders.stream()
                .collect(Collectors.groupingBy(
                        o -> o.productId,
                        Collectors.summingInt(o -> o.quantity)
                ));

        List<Map.Entry<String, Integer>> topProducts = productSales.entrySet()
                .stream().sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .limit(5).toList();

        System.out.println("=== AMAZON ORDER ANALYTICS DASHBOARD ===");
        System.out.println("Total Orders Today: " + totalOrdersToday);
        System.out.println("Total Revenue: ₹" + totalRevenue);
        System.out.println("Average Order Value: ₹" + avgOrder);
        System.out.println("Cancelled Orders: " + cancelledOrders);

        System.out.println("\nCategory Revenue");
        categoryRevenue.forEach((k, v) -> System.out.println(k + ": ₹" + v));

        System.out.println("\nPrime vs Non-Prime Revenue");
        primeRevenue.forEach((k, v) -> System.out.println((k ? "Prime" : "Non-Prime") + ": ₹" + v));

        System.out.println("\nTop Customers");
        topCustomers.forEach(e -> System.out.println(e.getKey() + " ₹" + e.getValue()));

        System.out.println("\nTop Products");
        topProducts.forEach(e -> System.out.println(e.getKey() + " units: " + e.getValue()));
    }
}


