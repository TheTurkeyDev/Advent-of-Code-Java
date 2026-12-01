package dev.theturkey.aoc.y2019;

import dev.theturkey.aoc.AOCPuzzle;

import java.util.List;

public class Year2019Day19 extends AOCPuzzle
{
	private boolean askingX = true;

	private final int[] pulled = new int[]{0};

	public Year2019Day19()
	{
		super("2019", "19");
	}

	@Override
	public void solve(List<String> inputStrs)
	{
		String program = inputStrs.get(0);
		IntCodeProgram currentProgram = new IntCodeProgram(program);
		long[] mem = currentProgram.copyFullMemory();

		int[][] map = new int[3000][3000];

		for(int y = 0; y < map.length; y++)
		{
			for(int x = 0; x < map[0].length; x++)
			{
				currentProgram = new IntCodeProgram(mem);
				while(!currentProgram.isHalted())
				{
					if(currentProgram.isWaitingForInput())
					{
						if(askingX)
							currentProgram.setInput(x);
						else
							currentProgram.setInput(y);

						askingX = !askingX;
					}


					int x2 = x;
					int y2 = y;
					currentProgram.execute((out) ->
					{
						map[y2][x2] = (int) out;
						if(out == 1)
						{
//							if(x2 > top.x)
//							{
//								top.x = x2;
//								top.y = y2;
//							}
//
//
//							//49,24
//							//29,49
//							if(y2 > bottom.y)
//							{
//								bottom.x = x2;
//								bottom.y = y2;
//							}
							pulled[0]++;
						}
					});
				}
			}
			System.out.println(y);
		}

		lap(pulled[0]);

		for(int y = 100; y < map.length; y++)
		{
			for(int x = 100; x < map[0].length; x++)
			{
				boolean found = true;
				for(int d = 0; d < 100; d++)
				{
					if(map[y + d][x + d] != 1)
					{
						found = false;
						break;
					}
				}

				if(found)
				{
					lap(x + ", " + y);
					return;
				}
			}
		}

	}
}