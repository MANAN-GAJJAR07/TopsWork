
public class Book {
	
//	Task-1
	
	int bookId;
	String title;
	String author;
	double price;
	int copiesAvailable;
	
	Book(){
		title = "untitled";
		author = "Unknown";
		price = 0;
		copiesAvailable = 1;
	}
	
	Book(int bookId,String title,String author,double price,int copiesAvailable){
		this.bookId=bookId;
		this.title=title;
		this.author=author;
		this.price=price;
		this.copiesAvailable=copiesAvailable;
	}
	
//	Task-2
//	Copy Constructor
	Book(Book other){
		this.bookId = other.bookId;
	    this.title = other.title;
	    this.author = other.author;
	    this.price = other.price;
	    this.copiesAvailable = other.copiesAvailable;
	}
	
//	Task-3
	
	boolean issueBook() {
	    return issueBook(1);
	}
	
	boolean issueBook(int copies) {
		if(copies > 0 && copiesAvailable >= copies) {
			copiesAvailable = copiesAvailable - copies;
			return true;
		}else {
			return false;
		}
	}
}
