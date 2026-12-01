package dev.theturkey.aoc.y2019;

import dev.theturkey.aoc.AOCPuzzle;
import dev.theturkey.aoc.Direction;
import dev.theturkey.aoc.Point;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Year2019Day15 extends AOCPuzzle
{
	private static final Map<Point, Integer> locations = new HashMap<>();
	private static Point currentLoc = new Point(0, 0);
	private static final List<Point> directions = new ArrayList<>();

	public Year2019Day15()
	{
		super("2019", "15");
	}

	@Override
	public void solve(List<String> inputStrs)
	{
		String program = inputStrs.get(0);
		IntCodeProgram currentProgram = new IntCodeProgram(program);

		Point insert = new Point(0, 0);
		locations.put(insert, 1);

		int[] currentDir = new int[]{4};

		while(!currentProgram.isHalted())
		{
			if(currentProgram.isWaitingForInput())
				currentProgram.setInput(currentDir[0]);

			currentProgram.execute((out) ->
			{
				Point markLoc = currentLoc;
				Direction direction = getDirectionFromInt(currentDir[0]);
				markLoc = markLoc.directionOffset(direction);
				if(out == 1 || out == 2)
					currentLoc = currentLoc.directionOffset(direction);

				if(!locations.containsKey(markLoc))
					locations.put(markLoc, (int) out);

				if(!directions.isEmpty())
				{
					Point toGo = directions.remove(0);
					if(currentLoc.row() > toGo.row())
						currentDir[0] = 2;
					else if(currentLoc.row() < toGo.row())
						currentDir[0] = 1;
					else if(currentLoc.col() > toGo.col())
						currentDir[0] = 3;
					else
						currentDir[0] = 4;
				}
				else
				{
					if(!locations.containsKey(currentLoc.directionOffset(Direction.UP)))
					{
						currentDir[0] = 1;
					}
					else if(!locations.containsKey(currentLoc.directionOffset(Direction.DOWN)))
					{
						currentDir[0] = 2;
					}
					else if(!locations.containsKey(currentLoc.directionOffset(Direction.LEFT)))
					{
						currentDir[0] = 3;
					}
					else if(!locations.containsKey(currentLoc.directionOffset(Direction.RIGHT)))
					{
						currentDir[0] = 4;
					}
					else
					{
						findNotVistied(directions, currentLoc);
						directions.remove(0);
						if(directions.isEmpty())
							currentProgram.haltProgram();
					}
				}
			});
		}

		List<Point> path = new ArrayList<>();
		goToEnd(path, new Point(0, 0));
		outputMap(path);
		lap((path.size() - 1));

		for(Point key : locations.keySet())
			if(locations.get(key) == 2)
				locations.put(key, 3);

		int i = 0;
		boolean full = false;
		while(!full)
		{
			i++;
			full = true;
			for(Point key : locations.keySet())
			{
				if(locations.get(key) == 3)
				{
					Point north = currentLoc.directionOffset(Direction.UP);
					if(locations.containsKey(north) && locations.get(north) != 0 && locations.get(north) != 3)
						locations.put(north, 4);
					Point south = currentLoc.directionOffset(Direction.DOWN);
					if(locations.containsKey(south) && locations.get(south) != 0 && locations.get(south) != 3)
						locations.put(south, 4);
					Point west = currentLoc.directionOffset(Direction.LEFT);
					if(locations.containsKey(west) && locations.get(west) != 0 && locations.get(west) != 3)
						locations.put(west, 4);
					Point east = currentLoc.directionOffset(Direction.RIGHT);
					if(locations.containsKey(east) && locations.get(east) != 0 && locations.get(east) != 3)
						locations.put(east, 4);
				}
				else if(locations.get(key) == 1)
				{
					full = false;
				}
			}

			for(Point key : locations.keySet())
				if(locations.get(key) == 4)
					locations.put(key, 3);
		}

		lap(i);
	}

	public boolean findNotVistied(List<Point> path, Point loc)
	{
		path.add(loc);
		Point north = loc.directionOffset(Direction.UP);
		Point south = loc.directionOffset(Direction.DOWN);
		Point west = loc.directionOffset(Direction.LEFT);
		Point east = loc.directionOffset(Direction.RIGHT);
		if(!locations.containsKey(north))
		{
			path.add(north);
			return true;
		}
		else if(!locations.containsKey(south))
		{
			path.add(south);
			return true;
		}
		else if(!locations.containsKey(west))
		{
			path.add(west);
			return true;
		}
		else if(!locations.containsKey(east))
		{
			path.add(east);
			return true;
		}
		else
		{
			if(locations.get(north) != 0 && !path.contains(north))
			{
				if(findNotVistied(path, north))
					return true;
				else
					path.remove(path.size() - 1);
			}
			if(locations.get(south) != 0 && !path.contains(south))
			{
				if(findNotVistied(path, south))
					return true;
				else
					path.remove(path.size() - 1);
			}
			if(locations.get(east) != 0 && !path.contains(east))
			{
				if(findNotVistied(path, east))
					return true;
				else
					path.remove(path.size() - 1);
			}
			if(locations.get(west) != 0 && !path.contains(west))
			{
				if(findNotVistied(path, west))
					return true;
				else
					path.remove(path.size() - 1);
			}

			return false;
		}
	}

	public boolean goToEnd(List<Point> path, Point loc)
	{
		path.add(loc);
		Point north = loc.directionOffset(Direction.UP);
		Point south = loc.directionOffset(Direction.DOWN);
		Point west = loc.directionOffset(Direction.LEFT);
		Point east = loc.directionOffset(Direction.RIGHT);
		if(locations.get(north) == 2)
		{
			path.add(north);
			return true;
		}
		else if(locations.get(south) == 2)
		{
			path.add(south);
			return true;
		}
		else if(locations.get(west) == 2)
		{
			path.add(west);
			return true;
		}
		else if(locations.get(east) == 2)
		{
			path.add(east);
			return true;
		}
		else
		{
			List<Point> shortestPath = new ArrayList<>();
			List<Point> subPath = new ArrayList<>(path);
			if(locations.get(north) != 0 && !path.contains(north))
				if(goToEnd(subPath, north))
					shortestPath = subPath;

			subPath = new ArrayList<>(path);
			if(locations.get(south) != 0 && !path.contains(south))
				if(goToEnd(subPath, south))
					if(subPath.size() < shortestPath.size() || shortestPath.isEmpty())
						shortestPath = subPath;

			subPath = new ArrayList<>(path);
			if(locations.get(east) != 0 && !path.contains(east))
				if(goToEnd(subPath, east))
					if(subPath.size() < shortestPath.size() || shortestPath.isEmpty())
						shortestPath = subPath;

			if(locations.get(west) != 0 && !path.contains(west))
				if(goToEnd(subPath, west))
					if(subPath.size() < shortestPath.size() || shortestPath.isEmpty())
						shortestPath = subPath;

			if(shortestPath.isEmpty())
			{
				path.remove(path.size() - 1);
				return false;
			}
			else
			{
				path.clear();
				path.addAll(shortestPath);
				return true;
			}
		}
	}

	public void outputMap(List<Point> path)
	{
		List<Point> keys = new ArrayList<>(locations.keySet());

		int lowX = Integer.MAX_VALUE;
		int highX = Integer.MIN_VALUE;
		int lowY = Integer.MAX_VALUE;
		int highY = Integer.MIN_VALUE;
		for(Point vec : keys)
		{
			if(vec.col() < lowX)
				lowX = vec.col();
			if(vec.col() > highX)
				highX = vec.col();

			if(vec.row() < lowY)
				lowY = vec.row();
			if(vec.row() > highY)
				highY = vec.row();
		}

		for(int y = highY; y >= lowY; y--)
		{
			for(int x = lowX; x <= highX; x++)
			{
				Point vec = new Point(x, y);
				if(currentLoc.equals(vec))
				{
					System.out.print("o");
				}
				else if(vec.equals(new Point(0, 0)))
				{
					System.out.print("S");
				}
				else if(path.contains(vec))
				{
					System.out.print("+");
				}
				else if(locations.containsKey(vec))
				{
					int tileId = locations.get(vec);
					if(tileId == 0)
						System.out.print("█");
					else if(tileId == 1)
						System.out.print(" ");
					else if(tileId == 2)
						System.out.print("x");
					else if(tileId >= 3)
						System.out.print(" ");
				}
				else
				{
					System.out.print(" ");
				}
			}
			System.out.println();
		}
	}

	public Direction getDirectionFromInt(int direction)
	{
		if(direction == 1)
			return Direction.DOWN;
		else if(direction == 2)
			return Direction.UP;
		else if(direction == 3)
			return Direction.LEFT;
		else
			return Direction.RIGHT;
	}
}
