//<p>Finish 'PgDesk.java' by processing 8 applications ('roomNo:age') that cover five outcomes: allotted, room full, invalid age, non-numeric text,
//and an entry like '102' with no age (which fails with `ArrayIndexOutOfBoundsException`). Use one catch block for each of the four exceptions, 
//a last `catch (Exception e)`, and a `finally` line, print the count per outcome, and submit the 'PgAllotment' folder with the output pasted as a comment. 
//Hint: Put `catch (Exception e)` last, or the code will not compile.</p>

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
