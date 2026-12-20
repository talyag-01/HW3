package il.ac.tau.cs.software1.collections;

import java.util.HashMap;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.ArrayList;
import java.util.Collections;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String, Integer>> tempMap = new HashMap<>();
		Map<Character, Integer> processMap = new HashMap<>();
		for (Map<Character, Set<String>> map : mapsList) {
			for (Map.Entry<Character, Set<String>> entry : map.entrySet()) {
				Character c = entry.getKey();
				Set<String> strings = entry.getValue();
				if (!tempMap.containsKey(c)) {
					tempMap.put(c, new HashMap<>());
				}
				Map<String, Integer> innerMap = tempMap.get(c);
				for (String s : strings) {
					innerMap.put(s, innerMap.getOrDefault(s, 0) + 1);
				}
			}	
		}
		for (Character c : tempMap.keySet()) {
			Map<String, Integer> innerMap= tempMap.get(c);
			int maxValue = 0;
			for (int i : innerMap.values()) {
				if (i > maxValue) {
					maxValue = i;
				}
			}
			processMap.put(c, maxValue);
			}
		return processMap;
	}
		

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		Comparator<Integer> comparator = (a, b) -> Double.compare(Math.cos(a % p), Math.cos(b % p));
		List<Integer> sortedList = new ArrayList<>(lst);
		Collections.sort(sortedList, comparator);
		return sortedList;
	}
}
