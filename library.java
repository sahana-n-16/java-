package libraryManagementSystem;	
import java.util.ArrayList;
	import java.util.HashMap;
     

	public class library {
	

	    private HashMap<String, book> books = new HashMap<>();

	    public boolean addBook(book book) {
	        if (books.containsKey(book.getbookId())) {
	            return false;
	        }
	        books.put(book.getbookId(), book);
	        return true;
	    }

	    public boolean removeBook(String id) {
	        book book = books.get(id);

	        if (book == null || book.isIssued()) {
	            return false;
	        }
	        books.remove(id);
	        return true;
	    }

	    public boolean issueBook(String id) {
	        book book = books.get(id);

	        if (book == null || book.isIssued()) {
	            return false;
	        }
	        book.setIssued(true);
	        return true;
	    }

	    public boolean returnBook(String id) {
	        book book = books.get(id);

	        if (book == null || !book.isIssued()) {
	            return false;
	        }
	        book.setIssued(false);
	        return true;
	    }

	    public book searchById(String id) {
	        return books.get(id);
	    }

	    public ArrayList<book> searchByTitle(String title) {
	        ArrayList<book> result = new ArrayList<>();
	        for (book b : books.values()) {
	            if (b.getTitle().equalsIgnoreCase(title)) {
	                result.add(b);
	            }
	        }
	        return result;
	    }

	    public ArrayList<book> searchByAuthor(String author) {
	        ArrayList<book> result = new ArrayList<>();
	        for (book b : books.values()) {
	            if (b.getAuthor().equalsIgnoreCase(author)) {
	                result.add(b);
	            }
	        }
	        return result;
	    }

	    public void displayAll() {
	        if (books.isEmpty()) {
	            System.out.println("No books available.");
	            return;
	        }
	        for (book b : books.values()) {
	            System.out.println(b);
	        }
	    }
	}


