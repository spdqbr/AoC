package com.spdqbr.aoc.y2026;
import com.spdqbr.aoc.Solution;

public class Day08 extends Solution {
	public static final int day = 8;
	public static final int year = 2026;
	
	public static void main(String[] args) {
//		DEBUG = true;
		(new Day08()).main(year, day, 0);
		(new Day08()).main(year, day, 1);
		(new Day08()).main(year, day, 2);
		(new Day08()).main(year, day, 3);
	}
	
	public String part1(String[] input) {
		String seed = input[0].split(" ")[1];
		int start = Integer.parseInt(input[1].split(": ")[1]);
		int length = Integer.parseInt(input[2].split(": ")[1]);
		
		StringBuilder sb = new StringBuilder();
		sb.append(seed);
		int i = 0;
		while(sb.length() < start+length) {
			for(int j = 2*i; j >= i; j--) {
				sb.append(sb.charAt(j));
			}
			i++;
		}
		return new String(sb.substring(start-1,start+length-1));
	}
	
	public static char getChar(long index, String seed) {
		if(index < seed.length()) {
			return seed.charAt((int)index);
		}
		long triN = 0;
		long n = 0;
		while((triN += n++) + n <= index - seed.length()) {}
		
		long offset = index - seed.length() - triN;
		return getChar(2*n - 2 - offset, seed);
	}
	
	public String part2(String[] input) {
		String seed = input[0].split(" ")[1];
		long start = Integer.parseInt(input[1].split(": ")[1]);
		int length = Integer.parseInt(input[2].split(": ")[1]);
		start += 100_000_000_000_000L;
		
		StringBuilder sb = new StringBuilder();
		for(int i = 0; i < length; i++) {
			sb.append(getChar(start+i-1, seed));
		}
		return new String(sb.toString());
	}
}
