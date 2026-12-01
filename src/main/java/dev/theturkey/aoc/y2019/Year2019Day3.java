package dev.theturkey.aoc.y2019;

import dev.theturkey.aoc.AOCPuzzle;
import dev.theturkey.aoc.Direction;
import dev.theturkey.aoc.Point;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Year2019Day3 extends AOCPuzzle
{
	private static final Map<Point, Integer> visitedPoints = new HashMap<>();

	public Year2019Day3()
	{
		super("2019", "3");
	}

	@Override
	public void solve(List<String> inputStrs)
	{
		String[] wire1 = inputStrs.get(0).split(",");
		Point currentPoint = new Point(0, 0);
		int steps = 1;
		for(String instruction : wire1)
		{
			Direction d = getDirFromChar(instruction.charAt(0));
			int distance = Integer.parseInt(instruction.substring(1));
			currentPoint = offsetPoint(currentPoint, d, distance, steps);
			steps += distance;
		}

		int currentShortestDist = Integer.MAX_VALUE;
		int currentShortestSteps = Integer.MAX_VALUE;
		String[] wire2 = inputStrs.get(1).split(",");
		currentPoint = new Point(0, 0);
		steps = 1;
		for(String instruction : wire2)
		{
			Point currentPointCache = new Point(currentPoint.row(), currentPoint.col());
			int distance = Integer.parseInt(instruction.substring(1));
			Direction d = getDirFromChar(instruction.charAt(0));
			int manhattanDist = this.offsetPointWDistCheck(currentPoint, d, distance);
			if(manhattanDist != -1 && manhattanDist < currentShortestDist)
				currentShortestDist = manhattanDist;

			currentPoint = new Point(currentPointCache.row(), currentPointCache.col());
			PointAndValue<Map<Point, Integer>> stepIntersections = this.offsetPointWStepCheck(currentPoint, getDirFromChar(instruction.charAt(0)), distance, steps);
			currentPoint = stepIntersections.p;
			steps += distance;

			for(Point point : stepIntersections.value.keySet())
			{
				int stepsSum = stepIntersections.value.get(point) + visitedPoints.get(point);
				if(stepsSum < currentShortestSteps)
					currentShortestSteps = stepsSum;
			}
		}

		lap(currentShortestDist);
		lap(currentShortestSteps);
	}

	public Point offsetPoint(Point p, Direction direction, int distance, int steps)
	{
		Point np = new Point(p.row(), p.col());
		for(int i = 0; i < distance; i++)
		{
			np = np.directionOffset(direction);
			visitedPoints.put(np, steps + i);
		}
		return np;
	}

	private int offsetPointWDistCheck(Point p, Direction direction, int distance)
	{
		Point np = new Point(p.row(), p.col());
		int closestIntersection = -1;
		for(int i = 0; i < distance; i++)
		{
			np = np.directionOffset(direction);
			if(visitedPoints.containsKey(np))
			{
				int manhattanDist = Math.abs(np.col()) + Math.abs(np.row());
				if(closestIntersection == -1 || manhattanDist < closestIntersection)
					closestIntersection = manhattanDist;
			}
		}

		return closestIntersection;
	}

	private PointAndValue<Map<Point, Integer>> offsetPointWStepCheck(Point p, Direction direction, int distance, int steps)
	{
		Point np = new Point(p.row(), p.col());
		Map<Point, Integer> stepIntesections = new HashMap<>();
		for(int i = 0; i < distance; i++)
		{
			np = np.directionOffset(direction);
			if(visitedPoints.containsKey(np))
				stepIntesections.put(np, steps + i);
		}

		return new PointAndValue<>(np, stepIntesections);
	}

	public Direction getDirFromChar(char c)
	{
		return switch(c)
		{
			case 'U' -> Direction.UP;
			case 'D' -> Direction.DOWN;
			case 'L' -> Direction.LEFT;
			default -> Direction.RIGHT;
		};
	}

	private record PointAndValue<T>(Point p, T value)
	{
	}
}
