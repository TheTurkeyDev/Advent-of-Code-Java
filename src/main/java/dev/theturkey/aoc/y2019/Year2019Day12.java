package dev.theturkey.aoc.y2019;

import dev.theturkey.aoc.AOCPuzzle;
import dev.theturkey.aoc.Point3;

import java.util.List;

public class Year2019Day12 extends AOCPuzzle
{
	private static final Point3[] initialPos = new Point3[4];
	private static final Point3[] moonsPos = new Point3[4];
	private static final Point3[] moonsVel = new Point3[4];

	public Year2019Day12()
	{
		super("2019", "12");
	}

	@Override
	public void solve(List<String> inputStrs)
	{
		for(int i = 0; i < inputStrs.size(); i++)
		{
			String moonPos = inputStrs.get(i);
			int x = Integer.parseInt(moonPos.substring(3, moonPos.indexOf(",")));
			int yIndex = moonPos.indexOf("y");
			int y = Integer.parseInt(moonPos.substring(yIndex + 2, moonPos.indexOf(",", yIndex)));
			int zIndex = moonPos.indexOf("z");
			int z = Integer.parseInt(moonPos.substring(zIndex + 2, moonPos.length() - 1));
			moonsPos[i] = new Point3(x, y, z);
			moonsVel[i] = new Point3(0, 0, 0);
			initialPos[i] = new Point3(x, y, z);
		}

		int step;
		for(step = 0; step < 1000; step++)
			step();

		int sum = 0;
		for(int i = 0; i < moonsPos.length; i++)
		{
			int pot = Math.abs(moonsPos[i].x()) + Math.abs(moonsPos[i].y()) + Math.abs(moonsPos[i].z());
			int kin = Math.abs(moonsVel[i].x()) + Math.abs(moonsVel[i].y()) + Math.abs(moonsVel[i].z());
			sum += pot * kin;
		}
		lap(sum);

		step = 0;
		for(int i = 0; i < moonsPos.length; i++)
		{
			moonsPos[i] = new Point3(initialPos[i].x(), initialPos[i].y(), initialPos[i].z());
			moonsVel[i] = new Point3(0, 0, 0);
		}

		int x = 0;
		int y = 0;
		int z = 0;
		do
		{
			step();
			step++;
			if(areEqual(0) && x == 0)
				x = step;
			if(areEqual(1) && y == 0)
				y = step;
			if(areEqual(2) && z == 0)
				z = step;
		}
		while(x == 0 || y == 0 || z == 0);

		lap(lcm(lcm(x, y), z));
	}

	public long gcd(long a, long b)
	{
		return a == 0 ? b : gcd(b % a, a);
	}

	public long lcm(long a, long b)
	{
		return (a * b) / gcd(a, b);
	}

	public boolean areEqual(int id)
	{
		for(int i = 0; i < moonsPos.length; i++)
		{
			if(moonsPos[i].x() != initialPos[i].x() && id == 0)
				return false;
			else if(moonsPos[i].y() != initialPos[i].y() && id == 1)
				return false;
			else if(moonsPos[i].z() != initialPos[i].z() && id == 2)
				return false;
		}

		for(Point3 vel : moonsVel)
		{
			if(vel.x() != 0 && id == 0)
				return false;
			else if(vel.y() != 0 && id == 1)
				return false;
			else if(vel.z() != 0 && id == 2)
				return false;
		}

		return true;
	}

	public void step()
	{
		for(int i = 0; i < moonsPos.length; i++)
		{
			for(int j = i + 1; j < moonsPos.length; j++)
			{
				Point3 moon1Pos = moonsPos[i];
				Point3 moon2Pos = moonsPos[j];
				Point3 moon1Vel = moonsVel[i];
				moonsVel[i] = new Point3(moon1Vel.x() + getGravityChange(moon1Pos.x(), moon2Pos.x()), moon1Vel.y() + getGravityChange(moon1Pos.y(), moon2Pos.y()), moon1Vel.z() + getGravityChange(moon1Pos.z(), moon2Pos.z()));
				Point3 moon2Vel = moonsVel[j];
				moonsVel[j] = new Point3(moon2Vel.x() + getGravityChange(moon2Pos.x(), moon1Pos.x()), moon2Vel.y() + getGravityChange(moon2Pos.y(), moon1Pos.y()), moon2Vel.z() + getGravityChange(moon2Pos.z(), moon1Pos.z()));
			}
		}
		for(int i = 0; i < moonsPos.length; i++)
			moonsPos[i] = moonsPos[i].add(moonsVel[i]);
	}

	public int getGravityChange(int axis1, int axis2)
	{
		if(axis1 < axis2)
			return 1;
		else if(axis1 > axis2)
			return -1;
		return 0;
	}
}
