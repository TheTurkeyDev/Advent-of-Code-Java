package dev.theturkey.aoc.y2025;

import dev.theturkey.aoc.AOCPuzzle;

import java.util.ArrayList;
import java.util.List;

public class Year2025Day06 extends AOCPuzzle
{
	public Year2025Day06()
	{
		super("2025", "6");
	}

	@Override
	public void solve(List<String> input)
	{
		String operands = input.get(input.size() - 1);
		List<Question> parts = new ArrayList<>();
		int cursor = 0;
		while(cursor < operands.length())
		{
			char ch = operands.charAt(cursor);
			char ch2 = ' ';
			int length = 0;
			while(ch2 == ' ')
			{
				length++;
				ch2 = operands.charAt(cursor + length + 1);
			}

			cursor += length + 1;
			parts.add(new Question(ch, length));
		}

		long part1 = 0;
		cursor = 0;
		for(Question q : parts)
		{
			int end = cursor + (q.length + 1);
			List<Integer> numbers = new ArrayList<>();
			for(int i = 0; i < input.size(); i++)
			{
				if(i == input.size() - 1)
				{
					long answer = q.c == '+' ? 0 : 1;
					for(int num : numbers)
					{
						if(q.c == '+')
							answer += num;
						else
							answer *= num;
					}
					part1 += answer;
				}
				else
				{
					String line = input.get(i);
					String num = line.substring(cursor, end == line.length() - 1 ? line.length() : end);
					System.out.println(num);
					numbers.add(Integer.parseInt(num.trim()));
				}
			}
			cursor = end;
		}

		lap(part1);
	}

	private record Question(char c, int length)
	{

	}
}