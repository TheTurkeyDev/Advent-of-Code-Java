package dev.theturkey.aoc.y2019;

import dev.theturkey.aoc.AOCPuzzle;
import dev.theturkey.aoc.Point;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Year2019Day10 extends AOCPuzzle
{
	public Year2019Day10()
	{
		super("2019", "10");
	}

	@Override
	public void solve(List<String> inputStrs)
	{
		List<Point> meteors = new ArrayList<>();

		for(int y = 0; y < inputStrs.size(); y++)
		{
			String line = inputStrs.get(y);
			char[] chars = line.toCharArray();
			for(int x = 0; x < chars.length; x++)
				if(chars[x] == '#')
					meteors.add(new Point(y, x));
		}

		Point currentLargest = new Point(0, 0);
		int mostMeteorsVisible = -1;

		for(Point origin : meteors)
		{
			int meteorsVisible = 0;
			for(Point meteor : meteors)
			{
				if(origin.equals(meteor))
					continue;

				Point ray = new Point(meteor.row() - origin.row(), meteor.col() - origin.col());
				int gcf = findGCF(Math.abs(ray.col()), Math.abs(ray.row()));
				ray = ray.divide(gcf);

				Point location = new Point(ray.row() + origin.row(), ray.col() + origin.col());
				int i = 1;
				boolean visible = true;

				while(!meteor.equals(location))
				{
					if(meteors.contains(location))
						visible = false;
					location = new Point((ray.row() * i) + origin.row(), (ray.col() * i) + origin.col());
					i++;
				}


				if(visible)
					meteorsVisible++;
			}

			if(meteorsVisible > mostMeteorsVisible)
			{
				mostMeteorsVisible = meteorsVisible;
				currentLargest = origin;
			}
		}

		lap(mostMeteorsVisible);

		Map<Point, List<Point>> asteriodLines = new HashMap<>();

		for(Point meteor : meteors)
		{
			if(currentLargest.equals(meteor))
				continue;

			Point ray = new Point(meteor.row() - currentLargest.row(), meteor.col() - currentLargest.col());
			int gcf = findGCF(Math.abs(ray.col()), Math.abs(ray.row()));
			ray = ray.divide(gcf);

			List<Point> asteriods = asteriodLines.computeIfAbsent(ray, k -> new ArrayList<>());

			int i = 0;
			while(i < asteriods.size())
			{
				if(asteriods.get(i).distanceTo(currentLargest) > meteor.distanceTo(currentLargest))
					break;
				i++;
			}

			asteriods.add(i, meteor);
		}

		List<Point> sortedVectors = new ArrayList<>(asteriodLines.keySet());
		sortedVectors.sort(angleCompare);
		Point lastDestroyed = null;
		int destroyed = 0;
		for(Point vector : sortedVectors)
		{
			List<Point> asteriods = asteriodLines.get(vector);
			if(!asteriods.isEmpty())
			{
				lastDestroyed = asteriods.remove(0);
				destroyed++;
				if(destroyed == 200)
					break;
			}
		}

		lap(lastDestroyed.col() * 100 + lastDestroyed.row());
	}

	public Comparator<Point> angleCompare = (o1, o2) ->
	{
		double o1Angle = Math.atan2(o1.row(), o1.col());
		if(o1Angle < -Math.PI / 2)
			o1Angle += Math.PI * 2;
		double o2Angle = Math.atan2(o2.row(), o2.col());
		if(o2Angle < -Math.PI / 2)
			o2Angle += Math.PI * 2;
		return Double.compare(o1Angle, o2Angle);
	};

	public int findGCF(int x, int y)
	{
		return y == 0 ? x : findGCF(y, x % y);
	}
}
