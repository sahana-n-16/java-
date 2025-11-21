package libraryManagementSystem;

public class book {
	

	    private String bookId;
	    private String title;
	    private String author;
	    private int year;
	    private boolean isIssued;

	    public book(String bookId, String title, String author, int year) {
	        this.bookId = bookId;
	        this.title = title;
	        this.author = author;
	        this.year = year;
	        this.isIssued = false;
	    }

	    public String getbookId() {
	        return bookId;
	    }

	    public String getTitle() {
	        return title;
	    }

	    public String getAuthor() {
	        return author;
	    }

	    public int getYear() {
	        return year;
	    }

	    public boolean isIssued() {
	        return isIssued;
	    }

	    public void setIssued(boolean issued) {
	        isIssued = issued;
	    }

	    @Override
	    public String toString() {
	        return "Book ID: " + bookId +
	                ", Title: " + title +
	                ", Author: " + author +
	                ", Year: " + year +
	                ", Issued: " + (isIssued ? "Yes" : "No");
	    }
	}


