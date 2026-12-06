package org.acme.challenges;

import java.util.List;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Challenge01 extends Challenge {
	@Override
	public Object execute(boolean sample) {
		Map<Integer, Integer> freqMap = new HashMap<>();

		try (Scanner scanner = new Scanner(getResourceAsStream(1, sample))) {
			while (scanner.hasNextInt()) {
				freqMap.compute(scanner.nextInt(), (k, v) -> v == null ? 1 : v + 1);
			}
		}

		List<Integer> orderedList = freqMap
				.keySet()
				.stream()
				.sorted((a, b) -> freqMap.get(a) - freqMap.get(b))
				.toList();

		int mostFrequent = 1;
		for (int i = orderedList.size() - 3; i < orderedList.size(); i++) {
			mostFrequent *= orderedList.get(i);
		}

		int leastFrequent = 1;
		for (int i = 0; i < 3; i++) {
			leastFrequent *= orderedList.get(i);
		}

		return Arrays.asList(mostFrequent, leastFrequent);
	}
}
