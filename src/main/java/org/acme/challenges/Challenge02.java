package org.acme.challenges;

import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Map;

public class Challenge02 extends Challenge {
	private static final char[] MAP = "roygbv".toCharArray();
	private static final Map<Character, Integer> ORDER = Map.of('r', 0, 'o', 5, 'y', 4, 'g', 3, 'b', 2, 'v', 1);

	private int seek(int cur, char target) {
		int pos = cur + 1;
		int rel = pos % MAP.length;
		while (MAP[rel] != target) {
			pos++;
			rel = pos % MAP.length;
		}
		return pos;
	}

	private char[] remap(char[] initialWalk) {
		return new String(initialWalk)
				.chars()
				.mapToObj((c) -> (char) c)
				.sorted((a, b) -> ORDER.get(a) - ORDER.get(b))
				.collect(StringBuilder::new, StringBuilder::append, StringBuilder::append)
				.toString()
				.toCharArray();
	}

	private int getWalkDistance(char[] walk) {
		int distance = 0;
		int cur = 0, next = 0;
		for (char c : walk) {
			next = seek(cur, c);
			distance += next - cur;
			cur = next;
		}
		return distance;
	}

	@Override
	public Object execute(boolean sample) {
		char[] walk;
		try (InputStream inputStream = getResourceAsStream(2, sample)) {
			walk = new String(inputStream.readAllBytes()).trim().toCharArray();
		} catch (IOException e) {
			return -1;
		}

		return Arrays.asList(getWalkDistance(walk), getWalkDistance(remap(walk)));
	}
}
