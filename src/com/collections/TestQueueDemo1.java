package com.collections;

import java.util.LinkedList;
import java.util.Queue;

public class TestQueueDemo1 {

	public static void main(String[] args) {
		Queue<Integer> q = new LinkedList<>();
		
		
//		IllegalStateException - if the element cannot be added at this time due to capacity restrictions
		q.add(10);
		q.add(20);
		q.add(30);
		q.add(40);
		q.add(50);
		
		System.out.println(q);
		
//		Retrieves and removes the head of this queue. 
//		The remove() and poll() methods differ only in their behavior when the queue is empty: 
//		the remove() method throws an exception, while the poll() method returns null.
		System.out.println(q.remove());
		
//		Retrieves, but does not remove, the head of this queue. This method differs 
//		from peek only in that it throws an exception if this queue is empty.
//		The element() and peek() methods return, but do not remove, the head of the queue.
		System.out.println(q.element()); //if queue is empty get ->  NoSuchElementException 	 
	}

}
