//3.
//<p>Add a 2D array `int[][] strikersOvers` with 5 rows (overs) and 6 columns (balls), holding the runs scored off each ball (0 to 6) by a second fictional team,
//'Surat Strikers'. Using nested loops, print it as a grid with each over's total at the end of its row and the innings total below the grid.</p>

package scoreCard;

public class suratStrikers {
	public static void main(String[] args) {
		int [][] strikersOver = {
				{1,2,4,1,1,6},
				{4,0,0,6,6,2},
				{1,2,0,1,4,6},
				{0,0,1,1,1,0},
				{4,0,1,1,1,6},
		};
		
		int totalRuns = 0;
		
		System.out.println("SuratStrikers Scorecard");
		
		for(int i = 0;i < strikersOver.length;i++) {
			int overTotal = 0;
			for(int j = 0;j < strikersOver[i].length;j++) {
				System.out.print(strikersOver[i][j] + " ");
				overTotal = overTotal + strikersOver[i][j];
			}
			System.out.println("| Over Total :" + overTotal);
			totalRuns = totalRuns + overTotal;
		}
		System.out.println("Total Runs = " + totalRuns);
	}
}
