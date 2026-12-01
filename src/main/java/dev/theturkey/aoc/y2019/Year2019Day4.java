package dev.theturkey.aoc.y2019;

import dev.theturkey.aoc.AOCPuzzle;

import java.util.ArrayList;
import java.util.List;

public class Year2019Day4 extends AOCPuzzle
{
	public Year2019Day4()
	{
		super("2019", "4");
	}

	@Override
	public void solve(List<String> inputStrs)
	{
		String[] passwordRange = inputStrs.get(0).split("-");
		String low = passwordRange[0];
		String high = passwordRange[1];
		List<Integer> validPasswords = new ArrayList<>();
		int currentPassword = Integer.parseInt(low);
		int endingPassword = Integer.parseInt(high);

		while(currentPassword <= endingPassword)
		{
			int[] currentPasswordDigits = convertToDigits(currentPassword);
			if(meetsCriteria(currentPasswordDigits))
				validPasswords.add(currentPassword);

			currentPassword++;
		}
		lap(validPasswords.size());
	}

	public boolean meetsCriteria(int[] password)
	{
		if(!checkAdjacentDigits(password))
			return false;

		return checkIncreasingDigits(password);
	}

	public boolean checkAdjacentDigits(int[] password)
	{
		int digitCounter = 0;
		int lastDigit = -1;
		for(int j : password)
		{
			if(lastDigit == j)
			{
				digitCounter++;
			}
			else
			{
				if(digitCounter == 2)
					return true;
				digitCounter = 1;
				lastDigit = j;
			}
		}

		return digitCounter == 2;
	}

	public boolean checkIncreasingDigits(int[] password)
	{
		for(int i = 1; i < password.length; i++)
			if(password[i] < password[i - 1])
				return false;
		return true;
	}

	public int[] convertToDigits(int pass)
	{
		return convertToDigits(String.valueOf(pass));
	}

	public int[] convertToDigits(String passString)
	{
		int[] digits = new int[6];
		for(int i = 0; i < digits.length; i++)
			digits[i] = Integer.parseInt(passString.substring(i, i + 1));
		return digits;
	}
}
