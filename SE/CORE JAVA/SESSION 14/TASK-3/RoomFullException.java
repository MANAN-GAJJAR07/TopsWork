
public class RoomFullException extends Exception {
	RoomFullException(int roomNo){
		super("Room" + roomNo + "is full");
	}
}
