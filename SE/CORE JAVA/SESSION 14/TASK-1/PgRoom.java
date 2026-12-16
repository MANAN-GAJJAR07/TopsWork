//<p>Open your 'PgAllotment' folder and create a custom checked exception `RoomFullException` in 'RoomFullException.java' that extends `Exception` 
//and whose constructor takes the room number and calls `super("Room " + roomNo + " is full")`. Change `PgRoom.allotBed()` to throw it with `throws RoomFullException`,
//and update 'PgDesk.java' to catch it. Hint: If you missed last session, first build `PgRoom` and a `PgDesk` that makes 3 allotment attempts on a room of capacity 2.</p>

public class PgRoom {
	int roomNo;
	int capacity;
	int occupied;
	
	PgRoom(int roomNo,int capacity){
		this.roomNo = roomNo;
		this.capacity = capacity;
		this.occupied = 0;
	}
	
	void allotBed() throws RoomFullException {
		if(occupied < capacity) {
			occupied ++;
			
			System.out.println("Bed alloted in room:" + roomNo);
			System.out.println("Occupied Beds:" + occupied);
		}else {
			throw new RoomFullException(roomNo); 
		}
	}
}
