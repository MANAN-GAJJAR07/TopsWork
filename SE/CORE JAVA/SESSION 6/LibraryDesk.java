package LibraryRegister;

public class LibraryDesk {
	public static void main(String[] args) {
		Book b1 = new Book();
			
			b1.bookId = 101;
			b1.title = "The Lost Kingdom";
	        b1.author = "Rahul Shah";
	        b1.price = 350;
	        b1.copiesAvailable = 3;

	        Book b2 = new Book();

	        b2.bookId = 102;
	        b2.title = "Dream World";
	        b2.author = "Amit Patel";
	        b2.price = 450;
	        b2.copiesAvailable = 2;

	        Book b3 = new Book();

	        b3.bookId = 103;
	        b3.title = "Mystery House";
	        b3.author = "Neha Mehta";
	        b3.price = 250;
	        b3.copiesAvailable = 4;

	        System.out.println(b1.bookId + " " + b1.title + " " + b1.author + " " + b1.price + " " + b1.copiesAvailable);

	        System.out.println(b2.bookId + " " + b2.title + " " + b2.author + " " + b2.price + " " + b2.copiesAvailable);

	        System.out.println(b3.bookId + " " + b3.title + " " + b3.author + " " + b3.price + " " + b3.copiesAvailable);

		
	}
}
