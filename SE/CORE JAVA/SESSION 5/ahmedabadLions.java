//1.
//<p>Write 'ScoreCard.java' for a 5-over match of a fictional team, 'Ahmedabad Lions'. Store 6 batter names in a `String[]` and their runs (each between 0 and 60) 
//in an `int[]`, both initialised with curly braces, and print each batter's name and runs with a `for` loop that uses the array's `length`.</p>

package scoreCard;

public class ahmedabadLions {
	public static void main(String[] args) {
		String [] names = {"Manan","Virat","Rohit","Rajat","Hardik"};
		int [] runs = {78,128,47,90,62};
		
		System.out.println("Ahmedabad Lions");
		for(int i = 0;i < names.length;i++) {
			System.out.println(names[i] + "=" + runs[i] + "Runs");
		}
	}
}
