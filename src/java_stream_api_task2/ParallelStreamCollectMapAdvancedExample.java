package java_stream_api_task2;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import java.util.stream.Collectors;

public class ParallelStreamCollectMapAdvancedExample {

    void main() {
        List<Student> students = Arrays.asList(
                new Student("Student1", Map.of("Math", 90, "Physics", 85)),
                new Student("Student2", Map.of("Math", 95, "Physics", 88)),
                new Student("Student3", Map.of("Math", 88, "Chemistry", 92)),
                new Student("Student4", Map.of("Physics", 60, "Math", 85)),
                new Student("Student5", Map.of("Physics", 78, "Chemistry", 65)),
                new Student("Student6", Map.of("Russian", 68, "Math", 85)),
                new Student("Student7", Map.of("Physics", 71, "Chemistry", 85)),
                new Student("Student8", Map.of("English", 78, "Chemistry", 80)),
                new Student("Student9", Map.of("Physics", 99, "Chemistry", 35)),
                new Student("Student10", Map.of("Physics", 60, "English", 84))
        );

        ConcurrentMap<String, Double> result = students.parallelStream()
                .map(it -> it.getGrades().entrySet())
                .flatMap(Collection::stream)
                .collect(Collectors.groupingByConcurrent(
                        Map.Entry::getKey, Collectors.averagingDouble(Map.Entry::getValue))
                )
                .entrySet()
                .parallelStream()
                .peek(it -> it.setValue(Math.round(it.getValue() * 100.0) / 100.0))
                .collect(Collectors.toConcurrentMap(Map.Entry::getKey, Map.Entry::getValue));

        IO.println(result);
    }
}
