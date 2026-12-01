package dev.theturkey.aoc.y2019;

import dev.theturkey.aoc.AOCPuzzle;

import java.util.List;

public class Year2019Day2 extends AOCPuzzle
{
	public Year2019Day2()
	{
		super("2019", "2");
	}

	@Override
	public void solve(List<String> inputStrs)
	{
		String[] rawStringList = inputStrs.get(0).split(",");
		long[] programReset = new long[rawStringList.length];
		for(int i = 0; i < rawStringList.length; i++)
			programReset[i] = Long.parseLong(rawStringList[i]);

		int noun = -1;
		int verb = 0;

		long memZero = 0;
		while(memZero != 19690720)
		{
			noun++;
			if(noun == 100)
			{
				noun = 0;
				verb++;
			}
			long[] programList = programReset.clone();
			programList[1] = noun;
			programList[2] = verb;
			IntCodeProgram currentProgram = new IntCodeProgram(programList);
			currentProgram.execute(System.out::println);
			memZero = currentProgram.getValueforParamMode(1, 0);
		}

		lap(100 * noun + verb);
	}
}
