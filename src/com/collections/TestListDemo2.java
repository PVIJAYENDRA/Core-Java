package com.collections;

import java.util.ArrayList;
import java.util.List;

public class TestListDemo2 {

	public static void main(String[] args) {
		List<Integer> list = new ArrayList<>();
		
		// 400 100 200 300 400 400
		list.add(400);
		list.add(1, 100);
		list.add(2, 200);
		list.add(400);
		
		list.add(3, 300);
		list.add(4, 400);
		
		
		System.out.println(list);
		
		List<String> teamA = new ArrayList<>();
		teamA.add("Gaikwad");
		teamA.add("Noor Ahmed");
		teamA.add("Dhoni");
		
		List<String> teamB = new ArrayList<>();
		
		teamB.add("Virat");
		teamB.add("Bhuvi");
		teamB.add("padikal");
		
		List<String> teamC = new ArrayList<>();
		teamC.add("Rohit");
		teamC.add("Tilak");
		teamC.add("Deepak");
		
		
		
		
		List<String> teamD = new ArrayList<>();
		teamD.addAll(teamA);
		teamD.addAll(teamB);
		teamD.addAll(1, teamC);
		
       System.out.println(teamD);
		
	}

}
