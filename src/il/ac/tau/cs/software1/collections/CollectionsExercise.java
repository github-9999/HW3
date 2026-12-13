package il.ac.tau.cs.software1.collections;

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
		for (Map<Character, Set<String>> dictionary : mapsList) {
			for (Map.Entry<Character, Set<String>> entry : dictionary.entrySet()) {
				Map<String, Integer> stringCounts = counts.get(entry.getKey());
				if (stringCounts == null) {
					stringCounts = new HashMap<>();
					counts.put(entry.getKey(), stringCounts);
				}
				for (String string : entry.getValue()) {
					stringCounts.put(string, stringCounts.getOrDefault(string, 0) + 1);
				}
			}
		}

		Map<Character, Integer> result = new HashMap<>();
		for (Map.Entry<Character, Map<String, Integer>> entry : counts.entrySet()) {
			int maximum = 0;
			for (int count : entry.getValue().values()) {
				if (count > maximum) {
					maximum = count;
				}
			}
			result.put(entry.getKey(), maximum);
		}
		return result;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> result = new ArrayList<>(lst);
		Collections.sort(result, new Comparator<Integer>() {
			@Override
			public int compare(Integer first, Integer second) {
				double firstCosine = Math.cos(first % p);
				double secondCosine = Math.cos(second % p);
				return Double.compare(firstCosine, secondCosine);
			}
		});
		return result;
	}
}
