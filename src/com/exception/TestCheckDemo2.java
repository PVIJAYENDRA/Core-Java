package com.exception;

import java.io.File;
import java.io.IOException;

public class TestCheckDemo2 {

	public static void main(String[] args) throws IOException {
		File f = new File("D:\\Test\\vijay.txt");
		f.createNewFile();
		
	}

}
