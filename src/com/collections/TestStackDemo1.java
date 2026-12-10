package com.collections;

import java.util.Stack;

public class TestStackDemo1 {

	public static void main(String[] args) {
		Stack<String> st = new Stack<>();
		
		st.push("Core Java");
		st.push("Mysql");
		st.push("JDBC");
		st.push("Servlets");
		st.push("JSP");
		st.push("Spring");
		st.push("SpringBoot");
		
//		When stack is empty we call pop() method we get the EmptyStackException 
		st.pop();
		
		
		System.out.println(st.peek());
		
		// with 1-based indexed accessing from the top 
		System.out.println(st.search("JSP"));
	}

}
