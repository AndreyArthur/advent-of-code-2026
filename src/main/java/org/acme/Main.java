package org.acme;

import org.acme.challenges.Challenge;

public class Main {
	private static Challenge getChallenge(int day) {
		try {
			Class<? extends Challenge> challengeClass = Class
					.forName(String.format("org.acme.challenges.Challenge%02d", day))
					.asSubclass(Challenge.class);

			return challengeClass.getDeclaredConstructor().newInstance();
		} catch (Exception e) {
			return null;
		}
	}

	public static void main(String[] args) {
		String usage = "Usage: aoc <day> [--sample|-s]";

		if (args.length < 1 || args.length > 2) {
			System.err.println(usage);
			return;
		}

		Integer day = null;
		Boolean sample = null;
		for (String arg : args) {
			if (day == null) {
				try {
					day = Integer.parseInt(arg);
					continue;
				} catch (NumberFormatException e) {}
			}

			if (sample == null) {
				if ("-s".equals(arg) || "--sample".equals(arg)) {
					sample = true;
				}
				continue;
			}
		}

		if (day == null) {
			System.err.println(usage);
			return;
		}

		if (sample == null) {
			sample = false;
		}

		System.out.println(getChallenge(day).execute(sample));
	}
}
