package HW15;

import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;
import java.time.LocalDate;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Product> products = new ArrayList<>();
        products.add(new Product(1, "Book", 300, true, LocalDate.of(2026, 11, 20)));
        products.add(new Product(2, "Toy", 150, false, LocalDate.of(2026, 11, 15)));
        products.add(new Product(3, "Book", 500, true, LocalDate.of(2026, 11, 18)));
        products.add(new Product(4,"Book", 100, false, LocalDate.of(2026, 12, 2)));
        products.add(new Product(5,"Toy", 400, true, LocalDate.of(2026, 10, 24)));

        List<Product> result = products.stream()
                .filter(product -> product.getType().equals("Book") && product.getPrice() > 250)
                .toList();
        List<Product> discountedBooks = products.stream()
                .filter(product -> product.getType().equals("Book") && product.isDiscount())
                        .map(product -> new Product(
                                product.getId(),
                                product.getType(),
                                product.getPrice() * 0.9,
                                product.isDiscount(),
                                product.getDateAdded()
                        ))
                .toList();

        Product cheapestBook = products.stream()
                .filter(product -> product.getType().equals("Book"))
                .min(Comparator.comparingDouble(Product::getPrice))
                .orElseThrow(() -> new RuntimeException());

        List<Product> latestProducts = products.stream()
                .sorted(Comparator.comparing(Product::getDateAdded).reversed())
                .limit(3)
                .toList();

        double totalPrice = products.stream()
                .filter(product -> product.getType().equals("Book"))
                .filter(product -> product.getPrice() <= 75)
                .filter(product -> product.getDateAdded().getYear() == LocalDate.now().getYear())
                .mapToDouble(Product::getPrice)
                .sum();

        Map<String, List<Product>> productsByType = products.stream()
                .collect(Collectors.groupingBy(Product::getType));

        productsByType.forEach((type, productList) -> {
            System.out.println("Тип: " + type);
            productList.forEach(System.out::println);
        });

        System.out.println("Общая стоимость: " + totalPrice);
        latestProducts.forEach(System.out::println);
        result.forEach(System.out::println);
        discountedBooks.forEach(System.out::println);
        System.out.println(cheapestBook);

    }
}
