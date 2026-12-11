public class Member {

    int memberId;
    String memberName;
    String city;
    int booksIssued;

    void borrow(Book book) {

        if (book.issueBook() == true) {

            booksIssued++;

            System.out.println("Issued: " + book.title);
        }

        else {

            System.out.println("Not available: " + book.title);
        }
    }
}