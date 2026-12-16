//<p>Create a folder 'PgAllotment' with a class `PgRoom` in 'PgRoom.java' (fields `roomNo`, `capacity`, `occupied`) whose method `allotBed()`
//adds 1 to `occupied`, or throws `new IllegalStateException("Room " + roomNo + " is full")` when the room is already full. In 'PgDesk.java',
//try to allot 3 beds in a room of capacity 2 using a loop, with the call inside try-catch, and print the exception's `getMessage()`. 
//Constraint: Do not create a custom exception class yet.</p>

public class PgRoom {
	int roomNo;
	int capacity;
	int occupied;
	
	PgRoom(int roomNo,int capacity){
		this.roomNo = roomNo;
		this.capacity = capacity;
		this.occupied = 0;
	}
	
	void allotBed() {
		if(occupied < capacity) {
			occupied ++;
			
			System.out.println("Bed alloted in room:" + roomNo);
			System.out.println("Occupied Beds:" + occupied);
		}else {
			throw new IllegalStateException("Room" + roomNo + "is full");
		}
	}
}
