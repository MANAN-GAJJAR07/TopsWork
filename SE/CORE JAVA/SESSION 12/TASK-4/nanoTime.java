
public class nanoTime {
	public static void main(String[] args) {
		
		long startTime = System.nanoTime();
		String text = "";
		for (int i = 1; i <= 3000; i++) {
		    text = text + "Report Line " + i + "\n";
		}
		long endTime = System.nanoTime();
		double stringTime = (endTime - startTime) / 1000000.0;


		startTime = System.nanoTime();
		StringBuilder builder = new StringBuilder();
		for (int i = 1; i <= 3000; i++) {
		    builder.append("Report Line ").append(i).append("\n");
		}
		endTime = System.nanoTime();
		double builderTime = (endTime - startTime) / 1000000.0;


		startTime = System.nanoTime();
		StringBuffer buffer = new StringBuffer();
		for (int i = 1; i <= 3000; i++) {
		    buffer.append("Report Line ").append(i).append("\n");
		}
		endTime = System.nanoTime();
		double bufferTime = (endTime - startTime) / 1000000.0;


		System.out.println("String Time: " + stringTime + " ms");
		System.out.println("StringBuilder Time: " + builderTime + " ms");
		System.out.println("StringBuffer Time: " + bufferTime + " ms");
	}
}
