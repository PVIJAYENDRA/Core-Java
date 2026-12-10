package com.collections;

import java.util.Enumeration;
import java.util.Iterator;
import java.util.Vector;


// Vector is legacy class
public class TestVectorDemo1 {

	public static void main(String[] args) {
		Vector<Integer> v = new Vector();
		
		v.addElement(10);
		v.addElement(20);
		v.addElement(10);
		v.addElement(20);
		v.addElement(10);
		v.addElement(20);
		v.addElement(10);
		v.addElement(20);
		v.addElement(10);
		v.addElement(20);
		
		v.addElement(10);
		v.addElement(20);
		
		// Enumeration is also a cursor to get the object elements one after another
//		Enumeration can work only for old classes like Vector & Stack
		Enumeration<Integer> ele = v.elements();
		
		while(ele.hasMoreElements()) {
			System.out.println(ele.nextElement());
		}
		
//		// Iterator is Universal cursor, can work for Any Collection Object.
//		Iterator<Integer> itr = v.iterator();
//		while(itr.hasNext()) {
//			System.out.println(itr.next());
//		}
		
		
		
	}

}
