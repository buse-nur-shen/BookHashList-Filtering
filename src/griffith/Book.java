package griffith;

// Buse Nur Shen - 3135928

public class Book {
	
	// The name of the book
    private String title;

    // The person who wrote the book
    private String author;

    // The company that published the book
    private String publisher;

    // This is the constructor. It sets the title, author, and publisher.
    public Book(String title, String author, String publisher) {
        this.title = title;
        this.author = author;
        this.publisher = publisher;
    }

    // This method returns the publisher name
    public String getPublisher() {
        return publisher;
    }

    // This method checks if two Book objects are the same
    @Override
    public boolean equals(Object o) {
        if (o instanceof Book) {
            Book b = (Book) o;
            return this.publisher.equalsIgnoreCase(b.publisher)
                && this.title.equalsIgnoreCase(b.title);
        }
        return false;
    }

    // This method returns a number that helps put the book in a hash table
    @Override
    public int hashCode() {
        return publisher.toLowerCase().hashCode();
    }

    // This method returns a string with book information
    @Override
    public String toString() {
        return "Title: " + title + ", Author: " + author +
               ", Publisher: " + publisher;
    }
}