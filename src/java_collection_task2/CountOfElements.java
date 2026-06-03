package java_collection_task2;

import java.util.HashMap;
import java.util.Map;

public class CountOfElements {

    void main() {
        IO.println(getCountOfElementsMap(new int[]{2, 0, 1, 3, 5, 6, 5, 3, 5, 2, 1, 6}));
    }

    public Map<Integer, Integer> getCountOfElementsMap(int[] array) {
        Map<Integer, Integer> result = new HashMap<>();
        for (Integer e : array) {
            int value = 1;
            if (result.containsKey(e))
                value = result.get(e) + 1;
            result.put(e, value);
        }
        return result;
    }
}
