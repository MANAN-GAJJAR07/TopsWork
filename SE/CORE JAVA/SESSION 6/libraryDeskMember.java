package LibraryRegister;

public class libraryDeskMember {
	public static void main(String[] args) {
		
Book[]  books = new Book[6];
		
		books[0] = new Book();
		books[0].bookId = 101;
		books[0].title = "The Lost Kingdom";
		books[0].author = "Rahul Shah";
		books[0].price = 350;
		books[0].copiesAvailable = 3;
		
		books[1] = new Book();
		books[1].bookId = 102;
		books[1].title = "Dream World";
		books[1].author = "Amit Patel";
		books[1].price = 450;
		books[1].copiesAvailable = 2;
		
		books[2] = new Book();
		books[2].bookId = 103;
		books[2].title = "Mystery House";
		books[2].author = "Neha Mehta";
		books[2].price = 250;
		books[2].copiesAvailable = 4;
		
		books[3] = new Book();
		books[3].bookId = 104;
		books[3].title = "Magic World";
		books[3].author = "Jay Patel";
		books[3].price = 500;
		books[3].copiesAvailable = 1;
		
		books[4] = new Book();
		books[4].bookId = 105;
		books[4].title = "Hidden Treasure";
		books[4].author = "Priya Shah";
		books[4].price = 300;
		books[4].copiesAvailable = 5;
		
		books[5] = new Book();
		books[5].bookId = 106;
		books[5].title = "Adventure Island";
		books[5].author = "Karan Mehta";
		books[5].price = 600;
		books[5].copiesAvailable = 2;
		
		Member m1 = new Member();
		
		m1.memberId = 1;
		m1.memberName = "Meena Trivedi";
		m1.city = "Ahmedabad";
		m1.booksIssued = 0;
		
		int maxIndex = 0;
		
		for(int i = 1;i < books.length;i++) {
			if(books[i].copiesAvailable > books[maxIndex].copiesAvailable) {
				maxIndex = i;
			}
		}
		System.out.println("Before Borrowing:");
		System.out.println("Book:" + books[maxIndex].title);
		System.out.println("Available Copies:" + books[maxIndex].copiesAvailable);
		System.out.println("Member Book Issued:" + m1.booksIssued);
		
		books[maxIndex].copiesAvailable--;
		m1.booksIssued++;
		
		System.out.println("\nAfter Borrowing");
		System.out.println("Book:" + books[maxIndex].title);
		System.out.println("Available Copies:" + books[maxIndex].copiesAvailable);
		System.out.println("Member Book Issued:" + m1.booksIssued);
	}
}
