package com.collections;

import java.util.LinkedList;
import java.util.Queue;

public class TestQueueDemo2 {

	public static void main(String[] args) {
		Queue<Integer> q = new LinkedList<>();

		
//		q.offer(10);
//		q.offer(23);
//		q.offer(16);
//		q.offer(2);
//		q.offer(19);
		q.offer(29);

		System.out.println(q.poll()); // null
		System.out.println(q.peek()); // null
		
		System.out.println(q);
		
		
	}

}
