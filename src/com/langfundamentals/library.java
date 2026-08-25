package com.langfundamentals;

public class library {
	
	static String LibraryName = "Bhaghat Singh";;
	static String LibrarianName = "Ramu";
	
	int bookId;
	String booktitle;
	String authorName;
	int availableCopies;
	
	// Instance Methods
	void displayBookdetails() {
		System.out.println("BookId : " + bookId);
		System.out.println("Book Title : " + booktitle);
		System.out.println("AuthorName : "+ authorName);
		System.out.println("Available Copies : "+ availableCopies);
	}
	
	void issueBook() {
		System.out.println("Booked Issued Successsfully");
		availableCopies--;
		System.out.println("After issued Available Books : "+ availableCopies);
	}
	
	// Static Methods
	public static void displayLibraryDetails() {
		System.out.println("Library Name : "+ LibraryName);
		System.out.println("Librarian Name : "+LibrarianName);
	}
	
	static void changeLibrarian() {
		LibrarianName = "Bob";
	}
	
	
	
	public static void main(String[] args) {
		library l1 = new library();
		l1.bookId = 101;
		l1.booktitle = "Wings of Fire";
		l1.authorName = "Abdul Kalam";
		l1.availableCopies = 10;
		displayLibraryDetails();
		l1.issueBook();		
		l1.displayBookdetails();
		LibrarianName =  "Alice";
		
		
		System.out.println("---------------------------------------------------");
		library l2 = new library();
		l2.bookId = 102;
		l2.booktitle = "Ignited Methods";
		l2.authorName = "Abdul Kalam";
		l2.availableCopies = 15;
		l2.issueBook();
		displayLibraryDetails();
		l2.displayBookdetails();
		
		
		
		
	
	
	}

}
