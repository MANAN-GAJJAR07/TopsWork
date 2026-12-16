
public class PgDesk {
	public static void main(String[] args) {
		PgRoom room = new PgRoom(101,2);
		
		for(int i = 1;i <= 3;i++) {
			try {
				System.out.println("Application:" + i);
				room.allotBed();
			} catch (IllegalStateException e) {
				System.out.println("Execption:" + e.getMessage());
			}
			System.out.println("-------------------");
		}
	}
}
