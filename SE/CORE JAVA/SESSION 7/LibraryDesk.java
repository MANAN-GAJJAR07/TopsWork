
public class LibraryDesk {
	public static void main(String[] args) {
		
		Book book1 = new Book();
		
		book1.bookId = 101;
		book1.title = "The Lost Kingdom";
		book1.author = "Rahul Shah";
		book1.price = 350;
		book1.copiesAvailable = 1;
		
//		Task-1
		
		System.out.println("Book:" + book1.title);
		System.out.println("Available Copies:" + book1.copiesAvailable);
		
		boolean result = book1.issueBook();
		
		System.out.println("Book Issued:" + result);
		System.out.println("Available Copies:" + book1.copiesAvailable);
		
		book1.returnBook();
		
		System.out.println("After Return:" + book1.copiesAvailable);
		
//		Task-2
		
		System.out.println("\nBook Fine Details");
		System.out.println("0 Days Late: " + book1.calculateFine(0));
		System.out.println("5 Days Late: " + book1.calculateFine(5));
		System.out.println("7 Days Late: " + book1.calculateFine(7));
		System.out.println("12 Days Late: " + book1.calculateFine(12));

//		Task-3
		Book[] shelf = new Book[1];
		shelf[0] = book1;
		System.out.println("\nLibrary Name: " + Book.libraryName);
		System.out.println("Total Copies: " + Book.totalCopies(shelf));
		
//		Task-4
		
		Member m1 = new Member();

        m1.memberId = 1;
        m1.memberName = "Meena Trivedi";
        m1.city = "Ahmedabad";
        m1.booksIssued = 0;
		
        System.out.println("\nFirst Borrow:");
        m1.borrow(book1);

        System.out.println("\nSecond Borrow:");
        m1.borrow(book1);

        System.out.println("\nReturning Book:");
        book1.returnBook();

        System.out.println("\nThird Borrow:");
        m1.borrow(book1);

        System.out.println("\n----- Final Details -----");

        System.out.println("Book Name: " + book1.title);
        System.out.println("Available Copies: " + book1.copiesAvailable);
        System.out.println("Member Name: " + m1.memberName);
        System.out.println("Books Issued: " + m1.booksIssued);
	}
}