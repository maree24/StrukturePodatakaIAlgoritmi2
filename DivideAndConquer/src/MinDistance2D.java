import java.util.Arrays;
import java.util.Comparator;

public class MinDistance2D {
	
	private Point2D[] points;
	
	public MinDistance2D(Point2D[] points) {
		
		if (points.length < 2)
			throw new IllegalArgumentException("Mora imati bar 2 tacke");
		
		this.points = points;
	}
	
	private class XComparator implements Comparator<Point2D> {
		
		public int compare(Point2D p1, Point2D p2) {
			
			double res = p1.x - p2.x;
			
			if (res > 0)
				return 1;
			else if (res < 0)
				return -1;
			else
				return 0;
		}
	}
	
	private class YComparator implements Comparator<Point2D> {
		
		public int compare(Point2D p1, Point2D p2) {
			
			double res = p1.y - p2.y;
			
			if (res > 0)
				return 1;
			else if (res < 0)
				return -1;
			else
				return 0;
		}
	}
	
	public double findDQ() {
		
		Arrays.sort(points, new XComparator());
		
		for (int i = 0; i < points.length - 1; i++) {
			
			if (points[i].coincident(points[i + 1]))
				return 0.0;
		}
		
		return findDQ(0, points.length - 1);
	}

	private double findDQ(int from, int to) {
		
		if (from == to)
			return Double.MAX_VALUE;
		
		if (to - from == 1)
			return points[from].dist(points[to]);
		
		
		int median = (to + from) / 2;
		double dl = findDQ(from, median);
		double dr = findDQ(median + 1, to);
		double minDist = Math.min(dl, dr);
		double minCrossing = findMinCrossing(from, to, median, minDist);
		
		return Math.min(minDist, minCrossing);
	}

	private double findMinCrossing(int from, int to, int median, double delta) {
		
		double medianX = points[median].x;
		
		Point2D[] box = new Point2D[points.length];
		int boxCnt = 0;
		
		for (int i = from; i <= to; i++) {
			
			if (Math.abs(points[i].x - medianX) < delta)
				box[boxCnt++] = points[i];
		}
		
		Arrays.sort(box, 0, boxCnt, new YComparator());
		
		double minDist = Double.MAX_VALUE;
		
		for (int i = 0; i < boxCnt - 1; i++) {
			
			Point2D current = points[i];
			
			for (int j = i + 1; j < boxCnt; i++) {
				
				if (box[j].y - current.y >= delta)
					break;
				
				double d = box[j].dist(current);
				
				if (d < minDist)
					minDist = d;
			}
		}
		
		return minDist;
	}
}	
