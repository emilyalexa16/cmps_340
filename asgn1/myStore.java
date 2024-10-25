/* myStore.java: The First Java JDBC Program
 * Compile: javac -cp "postgresql-42.7.4.jar" MyStore.java
 * Run: java -cp ".:postgresql-42.7.4.jar" MyStore
 * Description: This program uses JDBC with PostgreSQL to interact with a database which contains a single table for books. The program is a standalone Java application with a menu-driven user interface. The main users of the system are employees of a bookstore.
*/
import java.sql.*;
import java.util.Scanner;

public class MyStore {
	
	public static final String URL = "jdbc:postgresql://localhost:5432/mydb";
	public static final String USER = "dbuser";
	public static final String PASSWORD = "my@PSWD123";

	public static void main(String[] args) {
		try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);) {
			printMenu();
			Scanner scanner = new Scanner(System.in);
			scanner.useDelimiter("\n");
			int userSelection = 0;
			while (userSelection != 5) {
				userSelection = scanner.nextInt();
				switch (userSelection) {
					case 1:
						listAllBooks(connection);
						printMenu();
						break;
					case 2:
						searchBooksByGenre(connection, scanner);
						printMenu();
						break;
					case 3:
						addBook(connection, scanner);
						printMenu();
						break;
					case 4:
						deleteBook(connection, scanner);
						printMenu();
						break;
					case 5:
						break;
					default:
						System.out.println("Invalid selection. Select a number from 1-5."); 	
						printMenu();
				}	
			}				
			scanner.close();
		} catch (Exception e) { e.printStackTrace(); }
	}

	public static void listAllBooks(Connection connection) {
		String sql = "SELECT * FROM book ORDER BY title ASC";
		try (PreparedStatement ps = connection.prepareStatement(sql)) {
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				String isbn = rs.getString(1);
				String title = rs.getString(2);
				String publisher = rs.getString(3);
				String genre = rs.getString(4);
				double unitPrice = rs.getDouble(5);
				System.out.println(isbn + ", " + title + ", " + publisher + ", " + genre + ", " + unitPrice + " ");
			}
			System.out.println();
		} catch (Exception e) { e.printStackTrace(); }
	}

	public static void searchBooksByGenre(Connection connection, Scanner scanner) {
		String sql = "SELECT * FROM book WHERE genre = ? ORDER BY title ASC";
		try (PreparedStatement ps = connection.prepareStatement(sql)) {
			System.out.print("Enter a genre: ");
			String input = scanner.next();
			System.out.println(input + " books:");
			ps.setString(1, input);
			ResultSet rs = ps.executeQuery();
			if (!rs.next()) {
				System.out.println("No book found.");
			} else {
				do {
					String isbn = rs.getString(1);
					String title = rs.getString(2);
					String publisher = rs.getString(3);
					String genre = rs.getString(4);
					double unitPrice = rs.getDouble(5);
					System.out.println(isbn + ", " + title + ", " + publisher + ", " + genre + ", " + unitPrice + " ");
				} while (rs.next());
			}
			System.out.println();
		} catch (Exception e) { e.printStackTrace(); }

	}

	public static void addBook(Connection connection, Scanner scanner) {
		String sql = "INSERT INTO book VALUES (?, ?, ?, ?, ?)";
		try (PreparedStatement ps = connection.prepareStatement(sql)) {
			System.out.print("Enter the ISBN: ");
			String isbn = scanner.next();
			ps.setString(1, isbn);

			System.out.print("Enter the title: ");
			String title = scanner.next();
			ps.setString(2, title);

			System.out.print("Enter the publisher: ");
			String publisher = scanner.next();
			ps.setString(3, publisher);

			System.out.print("Enter the genre: ");
			String genre = scanner.next();
			ps.setString(4, genre);

			System.out.print("Enter the unit price: ");
			double unitPrice = scanner.nextDouble();
			ps.setDouble(5, unitPrice);

			ps.executeUpdate();
			System.out.println("Book added!");
			System.out.println();
		} catch (Exception e) {e.printStackTrace(); }
	}

	public static void deleteBook(Connection connection, Scanner scanner) {
		String sql = "DELETE FROM book WHERE isbn = ?";
		try(PreparedStatement ps = connection.prepareStatement(sql)) {
			System.out.println("Full book list:");
			listAllBooks(connection);
			System.out.print("Enter the ISBN of the book to be deleted: ");
			String isbn = scanner.next();
			ps.setString(1, isbn);
			ps.executeUpdate();
			System.out.println("New book list:");
			listAllBooks(connection);
		} catch (Exception e) { e.printStackTrace(); }
	}
	
	public static void printMenu() {
		System.out.println("Please choose an option:");
		System.out.println("1. Listing All Books");
		System.out.println("2. Search Books by Genre");
		System.out.println("3. Add a Book");
		System.out.println("4. Delete a Book");
		System.out.println("5. Quit");
		System.out.println();
	}
}
