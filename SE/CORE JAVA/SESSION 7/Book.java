//Tasks
//1.
//<p>Open your 'LibraryRegister' folder and add two instance methods to `Book`: `boolean issueBook()`, which reduces `copiesAvailable` by 1 
//and returns true only when a copy is available (otherwise false), and `void returnBook()`, which raises it by 1. 
//Replace the direct field changes in 'LibraryDesk.java' with calls to them. Hint: If you missed last session, first build `Book` with 
//its five fields and a `LibraryDesk` that creates 3 books.</p>
//2.
//<p>Add a method `double calculateFine(int daysLate)` to `Book` that returns ₹0 for 0 days late, ₹2 per day for the first 7 days, and ₹5 per day for every day after
//that. Call it from 'LibraryDesk.java' for 0, 5, 7 and 12 days late, and print the four fines (expected: ₹0, ₹10, ₹14 and ₹39).</p>
//3.
//<p>Add static members to `Book`: a `static String libraryName` holding a library name you invent, and a `static int totalCopies(Book[] shelf)` method that
//returns the total copies on a shelf. In 'LibraryDesk.java', print the library name as a heading and the total copies of your shelf, 
//calling both through the class name. Hint: Static members belong to the class, so write `Book.totalCopies(shelf)`, not `book1.totalCopies(shelf)`.</p>
//4.
//<p>Finish by adding a method `void borrow(Book book)` to `Member` that calls `book.issueBook()` and raises `booksIssued` only when it returns true,
//printing 'Issued: <title>' or 'Not available: <title>'. In 'LibraryDesk.java', borrow the same single-copy book twice (the second call must fail), 
//return it once with `returnBook()`, then borrow it a third time. Submit the 'LibraryRegister' folder.</p>


public class Book {
	int bookId;
	String title;
	String author;
	double price;
	int copiesAvailable;

	static String libraryName = "Tops Library";
//	Task-1
	
	boolean issueBook() {
		if(copiesAvailable > 0) {
			copiesAvailable--;
			return true;
		}else {
			return false;
		}
	}
	
	void returnBook() {
		copiesAvailable++;
		System.out.println("Available:" + title);
	}


//	Task-2

double calculateFine(int daysLate) {

    if (daysLate <= 7) {

        return daysLate * 2;
    }

    else {

        double fine = 7 * 2;

        int extraDays = daysLate - 7;

        fine = fine + (extraDays * 5);

        return fine;
    }
}

//	Task-3
static int totalCopies(Book[] shelf) {
	int total = 0;
	for(int i = 0;i < shelf.length;i++) {
		total = total + shelf[i].copiesAvailable;
	}
	return total;
	}
}