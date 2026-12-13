
public class LibraryDesk {
	public static void main(String[] args) {
		
		 Book b1 = new Book(101, "The Lost Kingdom", "Rahul Shah", 350, 3);
	     Book b2 = new Book(102, "Dream World", "Amit Patel", 450, 2);
	     Book b3 = new Book(103, "Mystery House", "Neha Mehta", 250, 4);
	     Book b4 = new Book(104, "Magic World", "Jay Patel", 500, 1);
	     Book b5 = new Book(105, "Hidden Treasure", "Priya Shah", 300, 5);
	     Book b6 = new Book();
	     
	     System.out.println(b1.title + " | " + b1.author + " | " + b1.price);
	     System.out.println(b2.title + " | " + b2.author + " | " + b2.price);
	     System.out.println(b3.title + " | " + b3.author + " | " + b3.price);
	     System.out.println(b4.title + " | " + b4.author + " | " + b4.price);
	     System.out.println(b5.title + " | " + b5.author + " | " + b5.price);
	     System.out.println(b6.title + " | " + b6.author + " | " + b6.price);

//	Task-2
	     
	     Book b7 = new Book(b1);
	     
	     b7.title = b1.title + " - 2nd Edition";
	     b7.price = b1.price + 50;
	     
	     System.out.println("----- Original Book -----");
	     System.out.println("Title: " + b1.title);
	     System.out.println("Price: " + b1.price);

	     System.out.println("\n----- Second Edition -----");
	     System.out.println("Title: " + b7.title);
	     System.out.println("Price: " + b7.price);
	     
//	Task-3
	     
	     Book testBook = new Book(201, "Ocean Mystery", "Riya Shah", 300, 4);
	     System.out.println("\n"+testBook.issueBook());
	     System.out.println(testBook.issueBook(2));
	     System.out.println(testBook.issueBook(3));
	     System.out.println("Available Copies: " + testBook.copiesAvailable);
	     
//	Task-4
	     
	     Member m1 = new Member("Manan");
	     Member m2 = new Member("Rahul", "Surat");
	     Member m3 = new Member("Priya");
	     Member m4 = new Member("Amit", "Ahmedabad");
	     
	     System.out.println("ID: " + m1.memberId + " Name: " + m1.memberName + " City: " + m1.city);
	     System.out.println("ID: " + m2.memberId + " Name: " + m2.memberName + " City: " + m2.city);
	     System.out.println("ID: " + m3.memberId + " Name: " + m3.memberName + " City: " + m3.city);
	     System.out.println("ID: " + m4.memberId + " Name: " + m4.memberName + " City: " + m4.city);
	}
}