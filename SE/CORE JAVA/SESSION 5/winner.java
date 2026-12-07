//4.
//<p>Finish 'ScoreCard.java' by comparing the Lions' total with the Strikers' total and printing 'Ahmedabad Lions won by X runs', 'Surat Strikers won by X runs' 
//or 'Match tied'. Create three sets of data, one for each result, run the program for each, and paste the three outputs as a comment at the end of the file.</p>


package scoreCard;

public class winner {
	public static void main(String[] args) {
		
		String [] names = {"Manan","Virat","Rohit","Dhoni","Rajat"};
		int [] runs = {19,34,12,10,20};
		
		int totalRuns = 0;
		int topRuns = runs[0];
		String topScorer = names[0];
		int count = 0;
		
		for(int i = 0;i < runs.length;i++) {
			totalRuns = totalRuns + runs[i];
		}
		
		for(int i = 0;i < runs.length;i++) {
			if(runs[i]>topRuns) {
				topRuns = runs[i];
				topScorer = names[i];
			}
			if(runs[i]>30) {
				count++;
			}
		}
		
		double average = totalRuns/runs.length;
		
		System.out.println("Total Runs = " + totalRuns);
		System.out.println("Top Scorer = " + topScorer);
		System.out.println("Top Runs = " + topRuns);
		System.out.println("Average = " + average);
		System.out.println("Batter scored 30 or more runs = " + count);
		
		int [][] strikerOvers = {
				{1,2,1,0,0,1},
				{4,0,1,1,2,0},
				{0,1,6,4,2,1},
				{1,1,4,2,4,6},
				{4,4,0,6,6,6}
		};
		
		int strikerTotal = 0;
		
		System.out.println("\nSuratStrikers Scorecard\n");
		
		for(int i = 0;i < strikerOvers.length;i++) {
			int overTotal = 0;
			for(int j = 0;j < strikerOvers[i].length;j++) {
				System.out.print(strikerOvers[i][j] + " ");
				overTotal = overTotal + strikerOvers[i][j];
			}
			System.out.println("| Over Total = " + overTotal);
			strikerTotal = strikerTotal + overTotal;
		}
		System.out.println("\nTotal Runs = " + strikerTotal);
		
		System.out.println("\nMatch Result");
		
		if(strikerTotal > totalRuns) {
			int difference = strikerTotal - totalRuns;
			System.out.println("SuratStrikers won by" + difference + "runs");
		}else if(totalRuns > strikerTotal) {
			int difference = totalRuns - strikerTotal;
			System.out.println("Ahmedabad Lions won by " + difference + "runs");
		}else {
			System.out.println("Match Tied");
		}
	}
}
