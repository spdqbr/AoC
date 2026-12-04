package com.spdqbr.aoc.y2026;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.spdqbr.aoc.Solution;
import com.spdqbr.aoc.utils.Pair;

public class Day04 extends Solution {
	public static final int day = 4;
	public static final int year = 2026;
	
	public static void main(String[] args) {
//		DEBUG = true;
		(new Day04()).main(year, day, 0);
		(new Day04()).main(year, day, 1);
		(new Day04()).main(year, day, 2);
		(new Day04()).main(year, day, 3);
	}
	
	public static int getMinLength(String barcode) {
		List<Pair<Character, Integer>> givens = new ArrayList<>();
		
		for(int i = 0; i < barcode.length(); i++) {
			if(barcode.charAt(i) != '?') {
				givens.add(new Pair<Character, Integer>(barcode.charAt(i), i));
			}
		}
		
		for(int i = 1; i < barcode.length()+1; i++) {
			Map<Integer, Character> instruction = new HashMap<>();
			boolean valid = true;
			for(Pair<Character, Integer> p : givens) {
				int position = p.right % i;
				if(instruction.containsKey(position) && instruction.get(position) != p.left) {
					valid = false;
					break;
				}
				
				instruction.put(position, p.left);
			}
			if(valid) {
				return i;
			}
		}
		return -1;
	}
	
	public String part1(String[] input) {
		int count = 0;
		for(String barcode : input) {
			count += getMinLength(barcode);
		}
		
		return ""+count;
	}
	
	public String part2(String[] input) {
		StringBuilder sb = new StringBuilder();
		for(String s : input) {
			sb.append(s);
		}
		return ""+getMinLength(sb.toString());
	}
}
