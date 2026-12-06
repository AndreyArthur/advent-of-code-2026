package org.acme.challenges;

import java.io.InputStream;

import org.acme.Main;

public abstract class Challenge {
	protected InputStream getResourceAsStream(int day, boolean sample) {
		return Main.class.getResourceAsStream(String.format("/challenge%02d/%s.txt", day, sample ? "sample" : "input"));
	}

	protected InputStream getResourceAsStream(int day) {
		return getResourceAsStream(day, false);
	}

	public abstract Object execute(boolean sample);
}
