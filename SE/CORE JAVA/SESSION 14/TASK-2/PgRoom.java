//<p>Create `InvalidAgeException` in 'InvalidAgeException.java' that stores the rejected age in a field returned by `getAge()`, and make `validateAge` in
//'PgDesk.java' throw it instead of the generic `Exception`. Catch it and print 'Age X is not allowed (17 to 60)' using `getAge()`.</p>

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
