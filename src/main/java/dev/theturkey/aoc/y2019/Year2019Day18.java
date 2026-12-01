package dev.theturkey.aoc.y2019;

import dev.theturkey.aoc.AOCPuzzle;
import dev.theturkey.aoc.Direction;
import dev.theturkey.aoc.Point;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Year2019Day18 extends AOCPuzzle
{
	private static final List<Node> doors = new ArrayList<>();

	public Year2019Day18()
	{
		super("2019", "18");
	}

	@Override
	public void solve(List<String> inputStrs)
	{
		char[][] map = new char[inputStrs.size()][inputStrs.get(0).length()];
		Point currentPos = null;

		for(int row = 0; row < inputStrs.size(); row++)
		{
			String line = inputStrs.get(row);
			for(int col = 0; col < line.length(); col++)
			{
				map[row][col] = line.charAt(col);

				if(line.charAt(col) == '@')
					currentPos = new Point(row, col);
				else if(Character.isUpperCase(line.charAt(col)))
					doors.add(new Node(line.charAt(col), 0, new Vector3I(col, row, 0)));
			}
		}


		int steps = findShortestSteps(map, currentPos, '@');
		lap(steps);
	}

	private static final List<Node> cache = new ArrayList<>();

	public int findShortestSteps(char[][] map, Point currentPos, char parent)
	{
		List<Node> nodes = getNodes(currentPos, map);
		int steps = 0;

		for(Node n : cache)
		{
			if(n.c == parent)
			{
				List<Character> copy = new ArrayList<>();
				for(Node n2 : nodes)
					copy.add(n2.c);

				boolean cached = true;
				for(Node n2 : n.gated)
				{
					if(copy.contains(n2.c))
						copy.remove((Character) n2.c);
					else
						cached = false;
				}

				if(cached && copy.isEmpty())
					return n.dist;
			}
		}

		for(Node n : nodes)
		{
			if(parent == '@')
				System.out.println("Here " + nodes.size());
			char[][] mapCopy = new char[map.length][map[0].length];

			for(int row = 0; row < mapCopy.length; row++)
				mapCopy[row] = map[row].clone();

			mapCopy[n.vec.y][n.vec.x] = '.';
			for(Node door : doors)
				if(Character.toLowerCase(door.c) == n.c)
					mapCopy[door.vec.y][door.vec.x] = '.';

			int pathSteps = findShortestSteps(mapCopy, new Point(n.vec.x, n.vec.y), n.c);
			if(steps == 0 || n.dist + pathSteps < steps)
				steps = n.dist + pathSteps;
		}

		Node cacheAdd = new Node(parent, steps, new Vector3I(0, 0, 0));
		cacheAdd.gated.addAll(nodes);
		cache.add(cacheAdd);

		return steps;
	}

	private List<Node> getNodes(Point pos, char[][] map)
	{
		List<Node> nodes = new ArrayList<>();
		List<Node> toReturn = new ArrayList<>();
		List<Vector3I> pointsCache = new ArrayList<>();
		List<Vector3I> visitedPoints = new ArrayList<>();
		Vector3I start = new Vector3I(pos.col(), pos.row(), 0);
		start.behind = '@';
		pointsCache.add(start);

		while(!pointsCache.isEmpty())
		{
			Vector3I currentPos = pointsCache.remove(0);
			if(visitedPoints.contains(currentPos))
				continue;
			visitedPoints.add(currentPos);


			if(map[currentPos.y][currentPos.x] != '.' && map[currentPos.y][currentPos.x] != '@')
			{
				Node node = new Node(map[currentPos.y][currentPos.x], currentPos.z, currentPos);
				nodes.add(node);
				if(currentPos.behind == '@')
				{
					if(Character.isLowerCase(node.c))
						toReturn.add(node);
				}
				else
				{
					for(Node node2 : nodes)
						if(node2.c == currentPos.behind)
							node2.gated.add(node);
				}

				if(Character.isUpperCase(node.c))
					currentPos.behind = node.c;
			}

			for(Direction d : Direction.values())
			{
				Vector3I movePos = currentPos.move(d);
				if(movePos.y >= 0 && movePos.y < map.length && movePos.x >= 0 && movePos.x < map[0].length && map[movePos.y][movePos.x] != '#')
					pointsCache.add(movePos);
			}
		}

		return toReturn;
	}

	private static class Node
	{
		Vector3I vec;
		char c;
		int dist;
		List<Node> gated = new ArrayList<>();

		public Node(char c, int dist, Vector3I vec)
		{
			this.c = c;
			this.dist = dist;
			this.vec = vec;
		}

		public String toString()
		{
			return c + "&" + Arrays.toString(gated.toArray(new Node[0]));
		}
	}

	private static class Vector3I
	{
		public int x;
		public int y;
		public int z;
		public char behind;

		public Vector3I(int x, int y, int z)
		{
			this.x = x;
			this.y = y;
			this.z = z;
		}

		public Vector3I(Vector3I v)
		{
			this(v.x, v.y, v.z);
			this.behind = v.behind;
		}

		public Vector3I move(Direction dir)
		{
			Vector3I vec;
			switch(dir)
			{
				case UP:
					vec = new Vector3I(x, y - 1, z + 1);
					vec.behind = behind;
					return vec;
				case DOWN:
					vec = new Vector3I(x, y + 1, z + 1);
					vec.behind = behind;
					return vec;
				case RIGHT:
					vec = new Vector3I(x + 1, y, z + 1);
					vec.behind = behind;
					return vec;
				case LEFT:
					vec = new Vector3I(x - 1, y, z + 1);
					vec.behind = behind;
					return vec;
			}
			return new Vector3I(this);
		}

		@Override
		public String toString()
		{
			return "(" + x + "," + y + "," + z + ")";
		}

		@Override
		public boolean equals(Object obj)
		{
			if(!(obj instanceof Vector3I vec))
				return false;

			return vec.x == x && vec.y == y;
		}
	}
}
