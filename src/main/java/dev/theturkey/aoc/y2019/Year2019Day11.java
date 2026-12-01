package dev.theturkey.aoc.y2019;

import dev.theturkey.aoc.AOCPuzzle;
import dev.theturkey.aoc.Direction;
import dev.theturkey.aoc.Point;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Year2019Day11 extends AOCPuzzle
{
	private static boolean colorOutput = true;
	private static Direction currentDirection = Direction.UP;
	private static Point currentLocation = new Point(0, 0);
	private static final Map<Point, Integer> colors = new HashMap<>();

	public Year2019Day11()
	{
		super("2019", "11");
	}

	@Override
	public void solve(List<String> inputStrs)
	{
		Scanner scanner = new Scanner(System.in);
		String program = inputStrs.get(0);

		colors.put(currentLocation, 0);
		int part1 = runProgram(program);
		lap(part1);

		colorOutput = true;
		currentDirection = Direction.UP;
		currentLocation = new Point(0, 0);
		colors.clear();
		colors.put(currentLocation, 1);
		runProgram(program);

		List<Point> sortedPositions = new ArrayList<>(colors.keySet());
		sortedPositions.sort((o1, o2) ->
		{
			if(o1.row() != o2.row())
				return Integer.compare(o1.row(), o2.row());
			else
				return Integer.compare(o1.col(), o2.col());
		});

		int smallestX = Integer.MAX_VALUE;
		for(Point vec : sortedPositions)
		{
			if(smallestX > vec.col())
				smallestX = vec.col();
		}

		int currenty = 0;
		for(Point vec : sortedPositions)
		{
			if(currenty != vec.row())
			{
				currenty = vec.row();
				System.out.println();
				int x = vec.col();
				while(x > smallestX)
				{
					System.out.print(" ");
					x--;
				}
			}

			if(colors.get(vec) % 2 == 1)
				System.out.print("█");
			else
				System.out.print(" ");
		}
		System.out.println();
		scanner.close();
	}

	private int runProgram(String program)
	{
		IntCodeProgram currentProgram = new IntCodeProgram(program);
		int[] panelsPainted = new int[]{0};
		while(!currentProgram.isHalted())
		{
			if(currentProgram.isWaitingForInput())
			{
				int colorAtPanel = colors.computeIfAbsent(currentLocation, k -> 0);
				if(colorAtPanel > 1)
					colorAtPanel -= 2;
				currentProgram.setInput(colorAtPanel);
			}

			currentProgram.execute((out) ->
			{
				int currentPanelColor = colors.get(currentLocation);
				if(colorOutput)
				{
					colors.put(currentLocation, (int) out + 2);
					if(currentPanelColor < 2 && currentPanelColor != out)
						panelsPainted[0]++;
				}
				else
				{
					currentDirection = out == 1 ? currentDirection.cycleCW() : currentDirection.cycleCCW();
					currentLocation = currentLocation.directionOffset(currentDirection);
				}
				colorOutput = !colorOutput;
			});
		}

		return panelsPainted[0];
	}
}
