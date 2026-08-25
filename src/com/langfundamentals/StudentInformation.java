package com.langfundamentals;

public class StudentInformation {
	int studentId;
	String studentName;
	int teluguMarks;
	int hindiMarks;
	int englishMarks;
	int totalMarks;
	float percentage;
	
	static String collegeName = "KLU";
	void calTotal() {
		totalMarks = teluguMarks + hindiMarks + englishMarks;
		
	}
	
	void percentage() {
		percentage = (totalMarks  * 100) / 300;
		
	}
	
	void display() {
		System.out.println("Student College : " + collegeName );
		System.out.println("Student Id : " + studentId);
		System.out.println("Student name : "+ studentName);
		System.out.println("Telugu Marks : "+ teluguMarks);
		System.out.println("Hindi Marks : "+ hindiMarks);
		System.out.println("English Marks : "+englishMarks);
		System.out.println("Total Marks : " + totalMarks);
		System.out.println("Percentage : " + percentage);
		
	}
	
	public static void main(String[] args) {
		
          StudentInformation s = new StudentInformation();
          s.studentId = 101;
          s.studentName = " Vijay";
          s.teluguMarks = 98;
          s.hindiMarks = 99;
          s.englishMarks = 95;
         
          
          s.calTotal();
          s.percentage();
          s.display();
		
	}

}
