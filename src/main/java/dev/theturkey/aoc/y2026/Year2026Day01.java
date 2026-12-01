package dev.theturkey.aoc.y2026;

import dev.theturkey.aoc.AOCPuzzle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Year2026Day01 extends AOCPuzzle
{
	public Year2026Day01()
	{
		super("2026", "1");
	}

	@Override
	public void solve(List<String> input)
	{
		// Stream way
		streamMethod(input);
		resetPartNum();
		// Regular way
		regularMethod(input);
	}

	public void streamMethod(List<String> input)
	{
		Map<String, Long> counts = input.stream().collect(Collectors.groupingBy(i -> i, Collectors.counting()));
		lap("Count Done", false);
		long part1 = counts.entrySet()
				.stream()
				.sorted((a, b) -> Math.toIntExact(b.getValue() - a.getValue()))
				.limit(3)
				.map(ic -> Integer.parseInt(ic.getKey()))
				.reduce(1, (a, b) -> a * b);
		lap(part1);

		long part2 = counts.entrySet()
				.stream()
				.sorted((a, b) -> Math.toIntExact(a.getValue() - b.getValue()))
				.limit(3)
				.map(ic -> Integer.parseInt(ic.getKey()))
				.reduce(1, (a, b) -> a * b);
		lap(part2);
	}

	public void regularMethod(List<String> input)
	{
		Map<String, Long> counts = new HashMap<>();
		for(String i : input)
			counts.compute(i, (k, v) -> v == null ? 1 : v + 1);

		lap("Count Done", false);
		List<Map.Entry<String, Long>> top3 = new ArrayList<>(counts.entrySet());
		top3.sort((a, b) -> Math.toIntExact(b.getValue() - a.getValue()));
		long part1 = 1;
		for(int i = 0; i < 3; i++)
			part1 *= Integer.parseInt(top3.get(i).getKey());
		lap(part1);

		List<Map.Entry<String, Long>> bot3 = new ArrayList<>(counts.entrySet());
		bot3.sort((a, b) -> Math.toIntExact(a.getValue() - b.getValue()));
		long part2 = 1;
		for(int i = 0; i < 3; i++)
			part2 *= Integer.parseInt(bot3.get(i).getKey());
		lap(part2);
	}
}
