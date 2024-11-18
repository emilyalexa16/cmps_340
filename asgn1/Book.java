
public class Book {
	private Long isbn;
	private String title;
	private String publisher;
	private String genre;
	private Double unitPrice;

	public Book(long isbn, String title, String publisher, String genre, double unitPrice) {
		this.isbn = isbn;
		this.title = title;
		this.publisher = publisher;
		this.genre = genre;
		this.unitPrice = unitPrice;
	}

	public Book() {
		this.isbn = null;
		this.title = null;
		this.publisher = null;
		this.genre = null;
		this.unitPrice = null;
	}


	public long getIsbn() {
		return isbn;
	}

	public String getTitle() {
		return title;
	}

	public String getPublisher() {
		return publisher;
	}

	public String getGenre() {
		return genre;
	}

	public double unitPrice() {
		return unitPrice;
	}
}
