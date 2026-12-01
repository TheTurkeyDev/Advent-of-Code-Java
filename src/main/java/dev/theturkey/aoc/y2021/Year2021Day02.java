package dev.theturkey.aoc.y2021;

import dev.theturkey.aoc.AOCPuzzle;

import java.util.List;

public class Year2021Day02 extends AOCPuzzle
{
	public Year2021Day02()
	{
		super("2021", "2");
	}

	@Override
	public void solve(List<String> input)
	{
		long depth = 0;
		long horizontal = 0;
		for(String s : input)
		{
			String[] instructionParts = s.split(" ");
			switch(instructionParts[0])
			{
				case "up":
					depth -= Integer.parseInt(instructionParts[1]);
					break;
				case "down":
					depth += Integer.parseInt(instructionParts[1]);
					break;
				case "forward":
					horizontal += Integer.parseInt(instructionParts[1]);
					break;
			}
		}

		lap(depth * horizontal);

		depth = 0;
		horizontal = 0;
		long aim = 0;
		for(String s : input)
		{
			String[] instructionParts = s.split(" ");
			switch(instructionParts[0])
			{
				case "up":
					aim -= Integer.parseInt(instructionParts[1]);
					break;
				case "down":
					aim += Integer.parseInt(instructionParts[1]);
					break;
				case "forward":
					horizontal += Integer.parseInt(instructionParts[1]);
					depth += aim * Integer.parseInt(instructionParts[1]);
					break;
			}
		}

		lap(depth * horizontal);
	}
}
