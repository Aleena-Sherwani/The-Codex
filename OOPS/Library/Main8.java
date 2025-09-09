package Library;
public class Main8 {
    public static void main(String[] args) {
        Library lib = new Library();

        // Add Books
        Book b1 = new Book("The Alchemist", "Paulo Coelho", 3);
        Book b2 = new Book("1984", "George Orwell", 2);
        lib.addBook(b1);
        lib.addBook(b2);

        // Add Members
        Member m1 = new Member("Aleena", 101);
        Member m2 = new Member("Sherwani", 102);
        lib.registerMember(m1);
        lib.registerMember(m2);

        // Borrow and Return
        m1.borrowBook(b1);
        m1.borrowBook(b2);
        m2.borrowBook(b1);

        lib.showBooks();
        lib.showMembers();

        m1.returnBook(b1);
        lib.showBooks();
    }
}