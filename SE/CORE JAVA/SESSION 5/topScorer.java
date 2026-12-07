//2.
//<p>Extend 'ScoreCard.java' to print the Lions' total runs using an enhanced for loop, the top scorer's name and runs using an indexed loop,
//the average runs per batter as a `double`, and how many batters scored 30 or more. Hint: Dividing two `int` values drops the decimals; 
//cast one of them to `double` first. Constraint: Do not use methods of the `Arrays` class; use loops.</p>

package scoreCard;

public class topScorer {
	public static void main(String[] args) {
		String [] names = {"Manan","Virat","Rohit","Rajat","Hardik"};
		int [] runs = {78,128,47,70,62};
		
		int totalRuns = 0;
		int topRuns = runs[0];
		String topScorer = names[0];
		int count = 0;
		
		for(int i = 0;i<runs.length;i++) {
			totalRuns = totalRuns + runs[i];
		}
		
		for(int i = 0;i<runs.length;i++) {
			if(runs[i] > topRuns) {
				topRuns = runs[i];
				topScorer = names[i];
			}
			
			if(runs[i]>=30) {
				count++;
			}
		}
		
		double average = totalRuns/runs.length;
		
		System.out.println("Total Runs = " + totalRuns);
		System.out.println("Top Scorer = " + topScorer);
		System.out.println("Top Scorer Runs = " + topRuns);
		System.out.println("Average Runs = " + average);
		System.out.println("Batters scored 30 or more runs = " + count);
	}
}
