package com.Fileio;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Employee implements Serializable{
	
	private static final long serialVersionUID = 1L;
	String username = "Vijay";
	transient String password = "Vijay@987";
}
public class TestSerializationDemo {

	public static void main(String[] args) throws IOException {
		System.out.println("main method started");
		
		Employee emp1 = new Employee();
		
		File f = new File("D:\\FILE_IO\\Vijay\\Employee.ser");
		FileOutputStream fos = new FileOutputStream(f);
		
		try (ObjectOutputStream oos = new ObjectOutputStream(fos)) {
			oos.writeObject(emp1);
			
		}
		
	}

}
