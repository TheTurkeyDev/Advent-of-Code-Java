package dev.theturkey.aoc.y2025;

import dev.theturkey.aoc.AOCPuzzle;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class Year2025Day10 extends AOCPuzzle
{
	public Year2025Day10()
	{
		super("2025", "10");
	}

	@Override
	public void solve(List<String> input)
	{
		List<Machine> machines = input.stream().map(line ->
		{
			int rightSquare = line.indexOf("]");
			int leftBrace = line.indexOf("{");
			List<Boolean> indicators = Arrays.stream(line.substring(1, rightSquare).split("")).map(c -> c.equals("#")).toList();
			List<List<Integer>> buttons = Arrays.stream(line.substring(rightSquare + 2, leftBrace - 1).split(" ")).map(s -> Arrays.stream(s.substring(1, s.length() - 1).split(",")).map(Integer::parseInt).toList()).toList();
			List<Integer> joltages = Arrays.stream(line.substring(leftBrace + 1, line.length() - 1).split(",")).map(Integer::parseInt).toList();
			List<Boolean> initialIndicators = indicators.stream().map(s -> false).toList();
			return new Machine(initialIndicators, indicators, buttons, joltages);
		}).toList();

		long part1 = 0;
		for(Machine machine : machines)
		{
			List<Integer> pushes = getInitSequence(machine, -1, 0);
			System.out.println(pushes);
			part1 += pushes == null ? Integer.MAX_VALUE : pushes.size();
		}
		lap(part1);
	}

	private List<Integer> getInitSequence(Machine machine, int buttonSkip, int depth)
	{
		if(depth == 10)
			return null;

		List<Integer> smallestPushes = null;
		for(int i = 0; i < machine.buttons.size(); i++)
		{
			if(buttonSkip == i)
				continue;
			List<Integer> button = machine.buttons.get(i);
			Machine updated = machine.pushButton(button);
			if(updated.isInitiated())
				return Arrays.asList(i);

			List<Integer> pushes = getInitSequence(updated, i, depth + 1);
			if(pushes != null)
			{
				pushes = new ArrayList<>(pushes);
				pushes.add(i);
				if(smallestPushes == null || pushes.size() < smallestPushes.size())
					smallestPushes = pushes;
			}
		}

		return smallestPushes;
	}

	private record Machine(List<Boolean> indicators, List<Boolean> indicatorsGoal, List<List<Integer>> buttons,
						   List<Integer> joltages)
	{
		public Machine pushButton(List<Integer> button)
		{
			List<Boolean> newIndicators = new ArrayList<>(indicators);
			for(int index : button)
				newIndicators.set(index, !newIndicators.get(index));
			return new Machine(newIndicators, indicatorsGoal, buttons, joltages);
		}

		public boolean isInitiated()
		{
			for(int i = 0; i < indicators.size(); i++)
				if(indicators.get(i) != indicatorsGoal.get(i))
					return false;
			return true;
		}
	}
}