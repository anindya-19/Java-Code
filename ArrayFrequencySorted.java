import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ArrayFrequencySorted {
    public static void main(String[] args) {
        int[] arr = { 2, 4, 2, 5, 4, 2, 4, 5, 4, 4 };

        Map<Integer, Integer> map = new HashMap<>();

        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        List<Map.Entry<Integer, Integer>> list = new ArrayList<>(map.entrySet());

        list.sort((a, b) -> {
            int result = a.getValue().compareTo(b.getValue());
            if (result == 0) {
                return a.getKey().compareTo(b.getKey());
            }
            return result;
        });

        for (Map.Entry<Integer, Integer> entry : list) {
            System.out.println(
                    entry.getKey() + " -> " + entry.getValue());
        }
    }
}