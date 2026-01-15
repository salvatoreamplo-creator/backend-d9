package org.example;

import java.util.stream.Collectors;

public class Application {
    Map<Customer, List<Order>> ordiniPerCliente =
            orders.stream()
                    .collect(Collectors.groupingBy(Order::getCustomer));
    Map<Customer, Double> totalePerCliente =
            orders.stream()
                    .collect(Collectors.groupingBy(
                            Order::getCustomer,
                            Collectors.summingDouble(Order::getTotal)
                    ));
    Optional<Product> prodottoPiuCostoso =
            products.stream()
                    .max(Comparator.comparingDouble(Product::getPrice));
    double mediaImporti =
            orders.stream()
                    .mapToDouble(Order::getTotal)
                    .average()
                    .orElse(0);

}
}
