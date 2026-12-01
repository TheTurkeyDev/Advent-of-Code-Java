package dev.theturkey.aoc.y2022;

import dev.theturkey.aoc.AOCPuzzle;
import dev.theturkey.aoc.Point;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class Year2022Day17 extends AOCPuzzle
{
	private static final List<Piece> pieces = new ArrayList<>();

	static
	{
		//Dash
		pieces.add(new Piece(new ArrayList<>(Arrays.asList(
				new Point(0, 0),
				new Point(0, 1),
				new Point(0, 2),
				new Point(0, 3)
		)), 4, 0));
		//Plus
		pieces.add(new Piece(new ArrayList<>(Arrays.asList(
				new Point(0, 0),
				new Point(0, 1),
				new Point(0, 2),
				new Point(1, 1),
				new Point(-1, 1)
		)), 3, -1));
		//Rev-L
		pieces.add(new Piece(new ArrayList<>(Arrays.asList(
				new Point(0, 0),
				new Point(0, 1),
				new Point(0, 2),
				new Point(1, 2),
				new Point(2, 2)
		)), 3, 0));
		//Stack
		pieces.add(new Piece(new ArrayList<>(Arrays.asList(
				new Point(0, 0),
				new Point(1, 0),
				new Point(2, 0),
				new Point(3, 0)
		)), 1, 0));
		//Box
		pieces.add(new Piece(new ArrayList<>(Arrays.asList(
				new Point(0, 0),
				new Point(1, 0),
				new Point(0, 1),
				new Point(1, 1)
		)), 2, 0));
	}

	public Year2022Day17()
	{
		super("2022", "17");
	}

	@Override
	public void solve(List<String> input)
	{
		List<HitData> hitData = new ArrayList<>();
		String jetPattern = input.get(0);
		Map<Integer, boolean[]> layers = new HashMap<>();
		int highest = 0;
		int pieceIndex = 0;
		int jetIndex = 0;
		long to = 1000000000000L;
		for(long i = 0; i < to; i++)
		{
			Piece piece = pieces.get(pieceIndex);
			boolean set = false;
			int startY = (highest - piece.yLow) + 4;
			Point offset = new Point(startY, 2);
			while(!set)
			{
				char jetChar = jetPattern.charAt(jetIndex);
				if(jetChar == '<')
					offset = new Point(offset.row(), Math.max(0, offset.col() - 1));
				else
					offset = new Point(offset.row(), Math.min(7 - piece.width, offset.col() + 1));

				jetIndex = (jetIndex + 1) % jetPattern.length();

				boolean sideHit = checkPiece(piece, offset, layers);
				if(sideHit)
				{
					if(jetChar == '<')
						offset = new Point(offset.row(), offset.col() + 1);
					else
						offset = new Point(offset.row(), offset.col() - 1);
				}

				offset = new Point(offset.row() - 1, offset.col());
				boolean hit = checkPiece(piece, offset, layers);
				if(hit)
					offset = new Point(offset.row() + 1, offset.col());

				if(hit)
				{
					set = true;
					for(Point p : piece.points)
					{
						Point pOffset = new Point(p.row() + offset.row(), p.col() + offset.col());
						layers.computeIfAbsent(pOffset.row(), e -> new boolean[7])[pOffset.col()] = true;
						if(pOffset.row() > highest)
							highest = pOffset.row();
					}

					HitData hd = new HitData(pieceIndex, jetIndex, offset.col(), highest, i);
					int indx = hitData.indexOf(hd);
					if(indx != -1)
					{
						HitData firstHD = hitData.get(indx);
						long dif = hd.iter - firstHD.iter;
						int heightChange = hd.height - firstHD.height;
						long remain = to - i;
						long cyclesMore = remain / dif;
						long left = remain % dif;
						HitData leftHD = null;
						for(HitData hitD : hitData)
						{
							if(hitD.iter == left)
							{
								leftHD = hitD;
								break;
							}
						}
						long height = hd.height + leftHD.height + (heightChange * cyclesMore);
						lap(height);
						return;
						//1564705882327
						//1514285714288
					}
					hitData.add(hd);
				}
			}
			pieceIndex = (pieceIndex + 1) % pieces.size();

			if(i == 98)
			{
				System.out.println("Start: " + highest); //147
			}
			if(i == 219)
			{
				System.out.println("Mid: " + highest); //337
			}
			if(i == 1803)
			{
				System.out.println("End: " + highest); //2800
			}
			if(i == 2021)
			{
				System.out.println("The End: " + highest); //3137
			}
		}

		lap(highest);
	}

	private boolean checkPiece(Piece piece, Point offset, Map<Integer, boolean[]> layers)
	{
		for(Point p : piece.points)
		{
			Point pOffset = new Point(p.row() + offset.row(), p.col() + offset.col());
			if(pOffset.row() == 0)
			{
				return true;
			}
			if(layers.computeIfAbsent(pOffset.row(), e -> new boolean[7])[pOffset.col()])
			{
				return true;
			}
		}
		return false;
	}

	private static class HitData
	{
		public int piece;
		public int jet;
		public int col;
		public int height;
		public long iter;

		public HitData(int piece, int jet, int col, int height, long iter)
		{
			this.piece = piece;
			this.jet = jet;
			this.col = col;
			this.height = height;
			this.iter = iter;
		}

		@Override
		public boolean equals(Object o)
		{
			if(this == o) return true;
			if(o == null || getClass() != o.getClass()) return false;
			HitData hitData = (HitData) o;
			return piece == hitData.piece && jet == hitData.jet && col == hitData.col;
		}

		@Override
		public int hashCode()
		{
			return Objects.hash(piece, jet, col);
		}
	}

	private static class Piece
	{
		public List<Point> points;
		public int width;
		public int yLow;

		public Piece(List<Point> points, int width, int yLow)
		{
			this.points = points;
			this.width = width;
			this.yLow = yLow;
		}
	}
}