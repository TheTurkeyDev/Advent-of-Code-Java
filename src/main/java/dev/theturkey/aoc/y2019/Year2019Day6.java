package dev.theturkey.aoc.y2019;

import dev.theturkey.aoc.AOCPuzzle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Year2019Day6 extends AOCPuzzle
{
	public Year2019Day6()
	{
		super("2019", "6");
	}

	@Override
	public void solve(List<String> inputStrs)
	{
		Map<String, List<String>> orbits = new HashMap<>();

		for(String orbit : inputStrs)
		{
			String[] orbitData = orbit.split("\\)");
			List<String> orbiting = orbits.computeIfAbsent(orbitData[0], k -> new ArrayList<>());
			orbiting.add(orbitData[1]);
		}

		lap(getTotalOrbits("COM", orbits, 0));

		List<String> youPath = getPathToObject("YOU", orbits);
		List<String> sanPath = getPathToObject("SAN", orbits);
		while(youPath.get(0).equals(sanPath.get(0)))
		{
			youPath.remove(0);
			sanPath.remove(0);
		}
		youPath.remove(youPath.size() - 1);
		sanPath.remove(sanPath.size() - 1);

		lap(youPath.size() + sanPath.size());
	}

	public int getTotalOrbits(String currentMass, Map<String, List<String>> orbits, int depth)
	{
		int sumOrbits = depth;

		if(orbits.containsKey(currentMass))
			for(String orbiting : orbits.get(currentMass))
				sumOrbits += getTotalOrbits(orbiting, orbits, depth + 1);

		return sumOrbits;
	}

	public List<String> getPathToObject(String toObject, Map<String, List<String>> orbits)
	{
		List<String> path = new ArrayList<>();
		if(toObject.equals("COM"))
		{
			path.add("COM");
		}
		else
		{
			for(String orbitCenter : orbits.keySet())
			{
				if(orbits.get(orbitCenter).contains(toObject))
				{
					path = getPathToObject(orbitCenter, orbits);
					path.add(toObject);
				}
			}
		}

		return path;
	}
}
