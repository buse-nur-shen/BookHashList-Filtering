package griffith;

// Buse Nur Shen - 3135928

import java.util.function.Predicate;


public class Test {
	
	public static void main(String[] args) {
        // Create a HashList for books with a specified bucket size
        int bucketSize = 5987;
        HashList<Book> books = new HashList<>(bucketSize);

        // Add example books to the list
        books.add(new Book("The Lord of the Rings: The Fellowship of the Ring", "J.R.R. Tolkien", "Del Rey Books"));
        books.add(new Book("The Hobbit", "J.R.R. Tolkien", "HarperCollins"));
        books.add(new Book("Dune", "Frank Herbert", "Del Rey Books"));
        books.add(new Book("To Kill a Mockingbird", "Harper Lee", "J.B. Lippincott & Co."));

        // Lambda function 1: Check if the title is longer than 50 characters
        Predicate<Book> titleLongerThan50 = book -> book.toString().length() > 50;

        // Lambda function 2: Check if the publisher is "Del Rey Books"
        Predicate<Book> publisherIsDelRey = book -> book.getPublisher().equalsIgnoreCase("Del Rey Books");

        // Filter books using the lambdas
        HashList<Book> longTitleBooks = filterBooks(titleLongerThan50, books);
        HashList<Book> delReyBooks = filterBooks(publisherIsDelRey, books);

        // Print the filtered books
        System.out.println("Books with long titles (longer than 50 characters):");
        longTitleBooks.displayLists();

        System.out.println("\nBooks published by Del Rey Books:");
        delReyBooks.displayLists();
    }

    /*
     * Filters books based on a condition.
     *
     * Checks each book in the list and adds it to the filtered list if it meets the condition.
     */
	public static HashList<Book> filterBooks(Predicate<Book> predicate, HashList<Book> books) {
	    // Create a HashList to store the filtered books
	    int bucketSize = 5987; // Use a prime number for the bucket size
	    HashList<Book> filteredBooks = new HashList<>(bucketSize);

	    // Go through each bucket and check each book
	    for (int i = 0; i < books.data.length; i++) {
	        for (Book book : books.data[i]) {
	            // If the book meets the condition, add it to the filtered list
	            if (predicate.test(book)) {
	                filteredBooks.add(book);
	            }
	        }
	    }

	    return filteredBooks;
    }
}