package griffith;

// Buse Nur Shen - 3135928

import java.io.*;

public class Main {
	
	public static void main(String[] args) {
        // Use a prime number bigger than 5000 (number of books)
        int bucketSize = 5987;

        // Make a new hash list for books
        HashList<Book> books = new HashList<>(bucketSize);

        // Name of the CSV file with book data
        String fileName = "books.csv";

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;

            // Read the first line (header) and skip it
            br.readLine();

            // Read every line of the file
            while ((line = br.readLine()) != null) {
                // Split the line by comma
                String[] parts = line.split(",");

                // Make sure there are at least 3 parts: title, author, publisher
                if (parts.length >= 3) {
                    String title = parts[0].trim();
                    String author = parts[1].trim();
                    String publisher = parts[2].trim();

                    // Make a new Book object and add it to the hash list
                    Book book = new Book(title, author, publisher);
                    books.add(book);
                }
            }

            // Show all buckets that have books
            books.displayLists();

            // Show how many buckets are used
            double percent = books.percentUsed();
            System.out.printf("\nPercentage of buckets used: %.2f%%\n", percent);

        } catch (IOException e) {
            // If there is an error reading the file, show a message
            System.out.println("\nError reading the file: " + e.getMessage());
        }
    }
}