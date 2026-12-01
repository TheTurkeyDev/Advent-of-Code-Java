package dev.theturkey.aoc.y2022;

import dev.theturkey.aoc.AOCPuzzle;
import dev.theturkey.aoc.Direction;
import dev.theturkey.aoc.Point;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Year2022Day23 extends AOCPuzzle
{
	public Year2022Day23()
	{
		super("2022", "23");
	}

	@Override
	public void solve(List<String> input)
	{
		Map<Point, Elf> elves = new HashMap<>();
		for(int row = 0; row < input.size(); row++)
		{
			String s = input.get(row);
			for(int col = 0; col < s.length(); col++)
			{
				if(s.charAt(col) == '#')
				{
					Point p = new Point(row, col);
					elves.put(p, new Elf(p));
				}
			}
		}

		boolean moved = true;
		int round = 1;
		while(moved)
		{
			List<Point> badLoc = new ArrayList<>();
			Map<Point, Elf> toMove = new HashMap<>();
			for(Elf e : elves.values())
			{
				Point p = e.getChoicePos(elves);
				if(!badLoc.contains(p))
				{
					if(toMove.containsKey(p))
					{
						Elf removed = toMove.remove(p);
						toMove.put(removed.pos, removed);
						toMove.put(e.pos, e);
						badLoc.add(p);
					}
					else
					{
						toMove.put(p, e);
					}
				}
				else
				{
					toMove.put(e.pos, e);
				}
			}
			elves = toMove;
			moved = false;
			for(Point p : elves.keySet())
			{
				Elf e = elves.get(p);
				if(!e.pos.equals(p))
					moved = true;
				e.pos = p;
			}

			//Part 2
			if(!moved)
				lap(round);

			//Part 1
			if(round == 10)
				lap(getEmpty(elves));
			round++;
		}
	}

	private int getEmpty(Map<Point, Elf> elves)
	{
		int minX = Integer.MAX_VALUE;
		int maxX = Integer.MIN_VALUE;
		int minY = Integer.MAX_VALUE;
		int maxY = Integer.MIN_VALUE;
		for(Point p : elves.keySet())
		{
			if(p.row() > maxY)
				maxY = p.row();
			if(p.row() < minY)
				minY = p.row();
			if(p.col() > maxX)
				maxX = p.col();
			if(p.col() < minX)
				minX = p.col();
		}

		int empty = 0;
		for(int row = minY; row <= maxY; row++)
		{
			for(int col = minX; col <= maxX; col++)
			{
				Point p = new Point(row, col);
				boolean contains = elves.containsKey(p);
				if(!contains)
					empty++;
			}
		}

		return empty;
	}

	private static class Elf
	{
		public Point pos;
		public List<Direction> choices = new ArrayList<>();

		public Elf(Point pos)
		{
			this.pos = pos;
			choices.add(Direction.UP);
			choices.add(Direction.DOWN);
			choices.add(Direction.LEFT);
			choices.add(Direction.RIGHT);
		}

		public Point getChoicePos(Map<Point, Elf> elves)
		{
			boolean skip = true;
			for(int row = -1; row < 2; row++)
			{
				for(int col = -1; col < 2; col++)
				{
					if(row == 0 && col == 0)
						continue;
					if(elves.containsKey(new Point(pos.row() + row, pos.col() + col)))
					{
						skip = false;
						break;
					}
				}
				if(!skip)
					break;
			}

			if(skip)
			{
				choices.add(choices.remove(0));
				return pos;
			}

			for(int i = 0; i < choices.size(); i++)
			{
				Direction d = choices.get(i);
				Point newPos = pos.directionOffset(d);
				if(elves.containsKey(newPos))
					continue;
				switch(d)
				{
					case UP, DOWN ->
					{
						if(elves.containsKey(new Point(newPos.row(), newPos.col() + 1)))
							break;
						if(elves.containsKey(new Point(newPos.row(), newPos.col() - 1)))
							break;
						choices.add(choices.remove(0));
						return newPos;
					}
					case LEFT, RIGHT ->
					{
						if(elves.containsKey(new Point(newPos.row() - 1, newPos.col())))
							break;
						if(elves.containsKey(new Point(newPos.row() + 1, newPos.col())))
							break;
						choices.add(choices.remove(0));
						return newPos;
					}
				}
			}
			choices.add(choices.remove(0));
			return pos;
		}
	}
}