package Library;
class Book {
    private String title;
    private String author;
    private int copiesAvailable;

    public Book(String title, String author, int copiesAvailable) {
        this.title = title;
        this.author = author;
        this.copiesAvailable = copiesAvailable;
    }

    public String getTitle() {
        return title;
    }

    public boolean isAvailable() {
        return copiesAvailable > 0;
    }

    public void borrowBook() {
        if (copiesAvailable > 0) {
            copiesAvailable--;
            System.out.println(title + " borrowed successfully.");
        } else {
            System.out.println(title + " is not available.");
        }
    }

    public void returnBook() {
        copiesAvailable++;
        System.out.println(title + " returned successfully.");
    }

    @Override
    public String toString() {
        return title + " by " + author + " (Available: " + copiesAvailable + ")";
    }
}
