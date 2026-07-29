package com.langfundamentals;

public class Student_1 {
/* Finding the how many identifiers
 * Unique Count: 15 (com, langfundamentals, Student_1, student_Id, String, student_Name, fee$, _age, 
 *                       studentInfo, System, out, println, main, args, s1)
 */
  int student_Id;
  String student_Name;
  double fee$;
  int _age;

  void studentInfo() {
      System.out.println("Student Info method called ");
  }

  public static void main(String[] args) {
      System.out.println("main method started !!");

      Student_1 s1 = new Student_1();
      System.out.println(s1.student_Id);//0
      System.out.println(s1.student_Name);//null
      s1.studentInfo();

      System.out.println("main method ended !!");
  }
}
