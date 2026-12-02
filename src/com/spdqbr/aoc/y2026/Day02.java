package com.spdqbr.aoc.y2026;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import com.spdqbr.aoc.Solution;
import com.spdqbr.aoc.utils.Utils;

public class Day02 extends Solution {
	public static final int day = 2;
	public static final int year = 2026;
	
	public static char[]  PATTERN = "roygbv".toCharArray();
	
	public static void main(String[] args) {
//		DEBUG = true;
		(new Day02()).main(year, day, 0);
		(new Day02()).main(year, day, 1);
		(new Day02()).main(year, day, 2);
		(new Day02()).main(year, day, 3);
	}
	
	public static int findOffset(char start, char target) {
		
		int startIndex = 0;
		while(PATTERN[startIndex] != start) startIndex++;
		
		int count = 1;
		while(PATTERN[(startIndex + count) % PATTERN.length] != target) count++;
		
		return count;
	}
	
	public String part1(String[] input) {
		char[] program = input[0].toCharArray();
		
		int distance = 0;
		char location = 'r';
		for(char c : program) {
			int d = findOffset(location, c);
			distance += d;
			location = c;
		}
		
		return ""+distance;
	}
	
	public static boolean isEmpty(Map<Character, Integer> program) {
		for(Character c : program.keySet()) {
			if(program.get(c) != 0) return false;
		}
		return true;
	}
	
	public String part2(String[] input) {
		Map<Character, Integer> program = Utils.tally(Utils.stringToCharlist(input[0]));
		for(char c : PATTERN) {
			if(!program.containsKey(c)) program.put(c, 0);
		}
		
		int location = 0;
		int index;
		StringBuilder pattern = new StringBuilder();
		while(!isEmpty(program)) {
			for(int i = 0; i < PATTERN.length; i++) {
				index = (location+PATTERN.length-i)%PATTERN.length;
				if(program.get(PATTERN[index]) != 0) {
					program.put(PATTERN[index], program.get(PATTERN[index])-1);
					pattern.append(PATTERN[index]);
					location = index;
					break;
				}
			}
		}
		
		return part1(new String[] { pattern.toString() });
	}
}
