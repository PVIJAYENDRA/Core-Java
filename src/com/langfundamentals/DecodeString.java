package com.langfundamentals;


import java.util.*;

public class DecodeString  {
	
    public static void main(String[] args) {
    	Scanner sc = new Scanner(System.in);
    	String s = sc.next(); 
    	
    //	Input1 : "2[a3[c]]"  --> acccaccc
    	
    //	Input2 : "3[a]2[bc]"  --> abcbcabcbcabcabcbc
    	
    	String result = decodeString(s);
        System.out.println("Encode Input : "+ s);
        System.out.println("Decoded Output: " + result);
        
        sc.close();
    }
	
	
	public static String decodeString(String str) {
		Stack<Character> st = new Stack<>();

        for (char c : str.toCharArray()) {
            if (c != ']') {
                st.push(c);
            } else {
                
                StringBuilder temp = new StringBuilder();
                while (!st.isEmpty() && st.peek() != '[') {
                    temp.insert(0, st.pop()); 
                }
                st.pop(); 

                StringBuilder countStr = new StringBuilder();
                while (!st.isEmpty() && Character.isDigit(st.peek())) {
                    countStr.insert(0, st.pop());
                }
                int count = Integer.parseInt(countStr.toString());

                
                String repeatedStr = temp.toString().repeat(count);
                for (char ch : repeatedStr.toCharArray()) {
                    st.push(ch);
                }
            }
        }

        
        StringBuilder result = new StringBuilder();
        while (!st.isEmpty()) {
            result.insert(0, st.pop());
        }
        
        return result.toString();
	}

}














