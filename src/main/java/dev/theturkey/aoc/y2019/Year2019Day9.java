package dev.theturkey.aoc.y2019;

import dev.theturkey.aoc.AOCPuzzle;

import java.util.List;

public class Year2019Day9 extends AOCPuzzle
{
	public Year2019Day9()
	{
		super("2019", "9");
	}

	@Override
	public void solve(List<String> inputStrs)
	{
		IntCodeProgram.Output output = out ->
		{
			if(out > 0)
				lap(out);
		};

		String program = inputStrs.get(0);
		IntCodeProgram currentProgram = new IntCodeProgram(program);
		runProgram(currentProgram, output, 1);
		currentProgram = new IntCodeProgram(program);
		runProgram(currentProgram, output, 2);
	}

	private void runProgram(IntCodeProgram currentProgram, IntCodeProgram.Output output, long input)
	{
		while(!currentProgram.isHalted())
		{
			if(currentProgram.isWaitingForInput())
				currentProgram.setInput(input);
			currentProgram.execute(output);
		}
	}
}
