package java_stream_api;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamCollectorsExample {

    void main() {
        List<Order> orders = List.of(
                new Order("Laptop", 1200.0),
                new Order("Smartphone", 800.0),
                new Order("Laptop", 1500.0),
                new Order("Tablet", 500.0),
                new Order("Smartphone", 900.0),
                new Order("Macbook", 1100.0),
                new Order("Iphone", 1300.0),
                new Order("Macbook", 2000.0)
        );

        Map<String, Double> result = orders.stream()
                .collect(
                        Collectors.groupingBy(Order::getProduct, Collectors.summingDouble(Order::getCost))
                )
                .entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .limit(3)
                .collect(Collectors.toMap(Map.Entry::getKey,
                        Map.Entry::getValue,
                        (a, b) -> a,
                        LinkedHashMap::new));

        IO.println(result);
    }
}
