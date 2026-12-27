package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String, Integer>> counts = new HashMap<>();
Map<Character, Integer> maxima = new HashMap<>();

for (Map<Character, Set<String>> dictionary : mapsList) {
    for (Map.Entry<Character, Set<String>> entry : dictionary.entrySet()) {
        Character key = entry.getKey();
        Map<String, Integer> stringCounts =
                counts.computeIfAbsent(key, unused -> new HashMap<>());
        int maximum = maxima.getOrDefault(key, 0);

        for (String value : entry.getValue()) {
            int count = stringCounts.merge(value, 1, Integer::sum);
            maximum = Math.max(maximum, count);
        }

        maxima.put(key, maximum);
    }
}

return maxima;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> sorted = new ArrayList<>(lst);
Comparator<Integer> byCosine = Comparator.comparingDouble(
        number -> Math.cos(number % p)
);
Collections.sort(sorted, byCosine);
return sorted;
	}
}
