package com.langfundamentals;


class Student{
	int sid;
	String sname;
	Address address = new Address();;
}

class Address{
	String city;
	String street;
	String state;
}


public class TestDataTypeDemo3 {

	public static void main(String[] args) {
       Student s = new Student();
       s.sid = 101;
       s.sname = "Vijayendra";
       
       // null dot any operation is NullPointerException
       // java.lang.NullPointerException: Cannot assign field "street" because "s.address" is null
       s.address.street = "KPHB";
       s.address.city = "Hyderabad";
       s.address.state = "TG";
       
       System.out.println(s.sid);
       System.out.println(s.sname);
       System.out.println(s.address.city);
       System.out.println(s.address.street);
       System.out.println(s.address.state);
       
       
       
       
	}

}
