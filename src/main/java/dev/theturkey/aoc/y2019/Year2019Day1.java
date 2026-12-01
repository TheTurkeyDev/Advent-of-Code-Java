package dev.theturkey.aoc.y2019;

import dev.theturkey.aoc.AOCPuzzle;

import java.util.List;

public class Year2019Day1 extends AOCPuzzle
{
	public Year2019Day1()
	{
		super("2019", "1");
	}

	@Override
	public void solve(List<String> inputStrs)
	{
		int sum = 0;
		for(String s : inputStrs)
			sum += (Integer.parseInt(s) / 3) - 2;
		lap(sum);

		sum = 0;
		for(String s : inputStrs)
		{
			int mass = Integer.parseInt(s);
			while(mass > 0)
			{
				int result = (mass / 3) - 2;
				if(result > 0)
					sum += result;
				mass = result;
			}
		}
		lap(sum);
	}
}
