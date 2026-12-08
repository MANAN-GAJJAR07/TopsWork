package LibraryRegister;

public class LibraryDesk1 {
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
		
		double totalValue = 0;
		
		System.out.println("--------Library Shelf-------");
		
		for(int i = 0;i < books.length;i++) {
			System.out.println(
					books[i].bookId + " " + books[i].title + " " + books[i].author + " " + books[i].price + " " + books[i].copiesAvailable);
			
			totalValue = totalValue + (books[i].price * books[i].copiesAvailable);
		}
		System.out.println("Total Shelf Value:" + totalValue);
	}
}
