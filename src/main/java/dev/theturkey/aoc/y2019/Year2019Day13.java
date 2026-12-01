package dev.theturkey.aoc.y2019;

import dev.theturkey.aoc.AOCPuzzle;

import java.util.List;

public class Year2019Day13 extends AOCPuzzle
{
	private static long score = 0;
	private static final int[][] board = new int[26][45];
	private static final int[] outputState = new int[]{0};

	private static boolean settingScore = false;
	private static int ballX = 0;
	private static int paddleX = 0;

	public Year2019Day13()
	{
		super("2019", "13");
	}

	@Override
	public void solve(List<String> inputStrs)
	{
		String program = inputStrs.get(0);
		IntCodeProgram currentProgram = new IntCodeProgram(program);
		currentProgram.setMemory(0, 2);

		int[] currentValues = new int[]{0, 0};
		while(!currentProgram.isHalted())
		{
			if(currentProgram.isWaitingForInput())
			{
//				displayGame(score, board);
				currentProgram.setInput(Integer.compare(ballX, paddleX));
			}

			currentProgram.execute((out) ->
			{
				if(outputState[0] == 0)
				{
					if(out == -1)
						settingScore = true;
					else
						currentValues[0] = (int) out;
				}
				else if(outputState[0] == 1)
				{
					currentValues[1] = (int) out;
				}
				else
				{
					if(settingScore)
					{
						score = out;
						settingScore = false;
					}
					else
					{
						if(out == 3)
							paddleX = currentValues[0];
						else if(out == 4)
							ballX = currentValues[0];
						board[currentValues[1]][currentValues[0]] = (int) out;
					}
				}

				outputState[0] = (outputState[0] + 1) % 3;
			});
		}

		int count = 0;
		for(int[] row : board)
			for(int col : row)
				if(col == 2)
					count++;

		lap(count);
		lap(score);
	}

	public void displayGame(long score, int[][] board)
	{
		System.out.println("SCORE: " + score);
		for(int[] row : board)
		{
			for(int col : row)
			{
				if(col == 0)
					System.out.print(" ");
				if(col == 1)
					System.out.print("▐");
				if(col == 2)
					System.out.print("▄");
				if(col == 3)
					System.out.print("_");
				if(col == 4)
					System.out.print(".");
			}
			System.out.println();
		}
	}
}
