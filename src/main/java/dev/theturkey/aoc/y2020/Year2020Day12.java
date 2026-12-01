package dev.theturkey.aoc.y2020;

import dev.theturkey.aoc.AOCPuzzle;
import dev.theturkey.aoc.Direction;

import java.util.List;

public class Year2020Day12 extends AOCPuzzle
{
	public Year2020Day12()
	{
		super("2020", "12");
	}

	@Override
	public void solve(List<String> inputStrs)
	{
		//Part 1
		int x = 0;
		int y = 0;
		Direction facing = Direction.RIGHT;

		for(String s : inputStrs)
		{
			int amount = Integer.parseInt(s.substring(1));
			switch(s.charAt(0))
			{
				case 'N':
					y += amount;
					break;
				case 'E':
					x += amount;
					break;
				case 'S':
					y -= amount;
					break;
				case 'W':
					x -= amount;
					break;
				case 'F':
					x += getDirXOffset(facing) * amount;
					y += getDirYOffset(facing) * amount;
					break;
				case 'L':
					for(int i = 0; i < amount / 90; i++)
						facing = facing.cycleCCW();
					break;
				case 'R':
					for(int i = 0; i < amount / 90; i++)
						facing = facing.cycleCW();
					break;
			}
		}

		lap(Math.abs(x) + Math.abs(y));


		//PART 2

		int sx = 0;
		int sy = 0;
		int wx = 10;
		int wy = 1;

		for(String s : inputStrs)
		{
			int amount = Integer.parseInt(s.substring(1));
			switch(s.charAt(0))
			{
				case 'N':
					wy += amount;
					break;
				case 'E':
					wx += amount;
					break;
				case 'S':
					wy -= amount;
					break;
				case 'W':
					wx -= amount;
					break;
				case 'F':
					sx = sx + wx * amount;
					sy = sy + wy * amount;
					break;
				case 'L':
					for(int i = 0; i < amount / 90; i++)
					{
						int temp = wy;
						wy = wx;
						wx = temp * -1;
					}
					break;
				case 'R':
					for(int i = 0; i < amount / 90; i++)
					{
						int temp = wy;
						wy = wx * -1;
						wx = temp;
					}
					break;
			}
		}

		lap(Math.abs(sx) + Math.abs(sy));
	}

	private int getDirXOffset(Direction d)
	{
		return switch(d)
		{
			case LEFT -> -1;
			case RIGHT -> 1;
			default -> 0;
		};
	}

	private int getDirYOffset(Direction d)
	{
		return switch(d)
		{
			case UP -> -1;
			case DOWN -> 1;
			default -> 0;
		};
	}
}
