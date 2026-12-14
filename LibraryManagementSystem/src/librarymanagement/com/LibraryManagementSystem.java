package librarymanagement.com;

import java.util.ArrayList;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.FileReader;
import java.io.BufferedReader;

public class LibraryManagementSystem {
	static ArrayList<Book> books = new ArrayList<>();

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		loadBooks();

		int choice;

		while (true) {

			System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
			System.out.println("1. Add Book");
			System.out.println("2. View All Books");
			System.out.println("3. Search Book");
			System.out.println("4. Issue Book");
			System.out.println("5. Return Book");
			System.out.println("6. Delete Book");
			System.out.println("7. Exit");

			System.out.print("Enter your choice: ");
			choice = sc.nextInt();

			if (choice == 1) {
				addBook(sc);
			} else if (choice == 2) {
				viewBooks();
			} else if (choice == 3) {
				searchBook(sc);
			} else if (choice == 4) {
				issueBook(sc);
			} else if (choice == 5) {
				returnBook(sc);
			} else if (choice == 6) {
				deleteBook(sc);
			} else if (choice == 7) {
				saveBooks();
				System.out.println("Thank you for using Library Management System!");
				break;
			} else {
				System.out.println("Invalid choice! Please enter a number between 1 and 7.");
			}
			System.out.println("You selected option: " + choice);
		}

		sc.close();
	}

	public static void addBook(Scanner sc) {

		System.out.print("Enter Book ID: ");
		int id = sc.nextInt();
		sc.nextLine();
		for (Book book : books) {

			if (book.getBookId() == id) {
				System.out.println("Book ID already exists!");
				return;
			}
		}
		System.out.print("Enter Book Name: ");
		String name = sc.nextLine();

		System.out.print("Enter Author Name: ");
		String author = sc.nextLine();

		Book book = new Book(id, name, author);

		books.add(book);
		System.out.println("Book added successfully!");

		saveBooks();
	}

	public static void viewBooks() {

		if (books.isEmpty()) {
			System.out.println("No books available!");
			return;
		}

		System.out.println("\n===== BOOK DETAILS =====");

		for (Book book : books) {
			System.out.println("Book ID: " + book.getBookId());
			System.out.println("Book Name: " + book.getBookName());
			System.out.println("Author Name: " + book.getAuthorName());
			System.out.println("Available: " + book.isAvailable());
			System.out.println("-------------------------");
		}
	}

	public static void searchBook(Scanner sc) {

		System.out.print("Enter Book ID to search: ");
		int id = sc.nextInt();

		boolean found = false;

		for (Book book : books) {

			if (book.getBookId() == id) {

				System.out.println("Book Found!");
				System.out.println("Book ID: " + book.getBookId());
				System.out.println("Book Name: " + book.getBookName());
				System.out.println("Author Name: " + book.getAuthorName());
				System.out.println("Available: " + book.isAvailable());

				found = true;
				break;
			}
		}

		if (!found) {
			System.out.println("Book not found!");
		}
	}

	public static void issueBook(Scanner sc) {

		System.out.print("Enter Book ID to issue: ");
		int id = sc.nextInt();

		boolean found = false;

		for (Book book : books) {

			if (book.getBookId() == id) {

				found = true;

				if (book.isAvailable()) {
					book.setAvailable(false);
					System.out.println("Book issued successfully!");

					saveBooks();
				} else {
					System.out.println("Book is already issued!");
				}

				break;
			}
		}

		if (!found) {
			System.out.println("Book not found!");
		}
	}

	public static void returnBook(Scanner sc) {

		System.out.print("Enter Book ID to return: ");
		int id = sc.nextInt();

		boolean found = false;

		for (Book book : books) {

			if (book.getBookId() == id) {

				found = true;

				if (!book.isAvailable()) {
					book.setAvailable(true);
					System.out.println("Book returned successfully!");

					saveBooks();
				} else {
					System.out.println("This book was not issued!");
				}

				break;
			}
		}

		if (!found) {
			System.out.println("Book not found!");
		}
	}

	public static void deleteBook(Scanner sc) {

		System.out.print("Enter Book ID to delete: ");
		int id = sc.nextInt();

		boolean found = false;

		for (Book book : books) {

			if (book.getBookId() == id) {

				books.remove(book);
				found = true;

				System.out.println("Book deleted successfully!");
				break;
			}
		}

		if (!found) {
			System.out.println("Book not found!");
		}
	}

	public static void saveBooks() {

		try {
			BufferedWriter writer = new BufferedWriter(new FileWriter("books.txt"));

			for (Book book : books) {

				writer.write(book.getBookId() + "," + book.getBookName() + "," + book.getAuthorName() + ","
						+ book.isAvailable());

				writer.newLine();
			}

			writer.close();

			System.out.println("Books saved successfully!");

		} catch (IOException e) {
			System.out.println("Error while saving books!");
		}
	}

	public static void loadBooks() {

		try {
			BufferedReader reader = new BufferedReader(new FileReader("books.txt"));

			String line;

			while ((line = reader.readLine()) != null) {

				String[] data = line.split(",");

				int id = Integer.parseInt(data[0]);
				String name = data[1];
				String author = data[2];
				boolean available = Boolean.parseBoolean(data[3]);

				Book book = new Book(id, name, author);
				book.setAvailable(available);

				books.add(book);
			}

			reader.close();

			System.out.println("Books loaded successfully!");

		} catch (IOException e) {
			System.out.println("No previous book records found!");
		}
	}
}