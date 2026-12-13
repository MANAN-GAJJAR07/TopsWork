
public class Member {
	int memberId;
    String memberName;
    String city;
    int booksIssued;

    static int nextId = 1001;
    
    Member(String memberName){
    	this(memberName,"Not Given");
    }
    
    Member(String memberName,String city){
    	this.memberId = nextId;
    	nextId++;
    	
    	this.memberName = memberName;
        this.city = city;
        this.booksIssued = 0;
    }
}
