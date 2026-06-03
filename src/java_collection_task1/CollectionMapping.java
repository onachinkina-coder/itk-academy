package java_collection_task1;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class CollectionMapping {

    void main() {
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(20);
        list.add(3);
        list.add(11);

        List<Integer> result = arrayMapping(list, new Function<Integer, Integer>() {
            @Override
            public Integer apply(Integer e) {
                return e * e;
            }
        });

        IO.println(result);
    }

    public <T> List<T> arrayMapping(List<T> list, Function<T, T> function) {
        List<T> result = new ArrayList<T>();
        for (T e : list) {
            result.add(function.apply(e));
        }
        return result;
    }
}