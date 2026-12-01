package com.spdqbr.aoc.y2026;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.spdqbr.aoc.Solution;
import com.spdqbr.aoc.utils.Utils;

public class Day01 extends Solution {
	public static final int day = 1;
	public static final int year = 2026;
	
	public static void main(String[] args) {
//		DEBUG = true;
		(new Day01()).main(year, day, 0);
		(new Day01()).main(year, day, 1);
		(new Day01()).main(year, day, 2);
		(new Day01()).main(year, day, 3);
	}
	
	public String part1(String[] input) {
		final Map<String, Integer> m = new HashMap<>();
		
		for(String s : input) {
			if(!m.containsKey(s)) {
				m.put(s, 0);
			}
			
			m.put(s, m.get(s)+1);
		}
		
		List<String> keys = Utils.sortByMap(m);
		
		long mul = 1;
		for(int i = 0; i < 3; i++) {
			System.out.println(keys.get(keys.size()-1-i));
			mul *= Long.parseLong(keys.get(keys.size()-1-i));
		}
				
		return ""+mul;
	}
	
	public String part2(String[] input) {
		final Map<String, Integer> m = new HashMap<>();
		
		
		for(String s : input) {
			if(!m.containsKey(s)) {
				m.put(s, 0);
			}
			
			m.put(s, m.get(s)+1);
		}
		
		List<String> keys = Utils.sortByMap(m);
		
		long mul = 1;
		for(int i = 0; i < 3; i++) {
			System.out.println(keys.get(i));
			mul *= Long.parseLong(keys.get(i));
		}
				
		return ""+mul;
	}
}
