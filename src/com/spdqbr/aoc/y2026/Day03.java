package com.spdqbr.aoc.y2026;
import java.util.HashSet;
import java.util.Set;

import com.spdqbr.aoc.Solution;

public class Day03 extends Solution {
	public static final int day = 3;
	public static final int year = 2026;
	
	public static void main(String[] args) {
//		DEBUG = true;
		(new Day03()).main(year, day, 0);
		(new Day03()).main(year, day, 1);
		(new Day03()).main(year, day, 2);
		(new Day03()).main(year, day, 3);
	}
	
	public String part1(String[] input) {
		boolean[][] map = new boolean[input.length][input[0].length()];
		for(int row = 0; row < input.length; row++) {
			for(int col = 0; col < input[row].length(); col++) {
				map[row][col] = input[row].charAt(col) == '#';
			}
		}
		
		int count = 0;
		for(int step = 1; step < map.length; step++) {
			for(int row = 0; row + step < input.length; row++) {
				for(int col = 0; col + step < input[row].length(); col++) {
					if(map[row][col] && map[row+step][col] && map[row][col+step] && map[row+step][col+step]) count ++;
				}
			}
		}
		
		return ""+count;
	}
	
	public String part2(String[] input) {
		boolean[][] map = new boolean[input.length][input[0].length()];
		for(int row = 0; row < input.length; row++) {
			for(int col = 0; col < input[row].length(); col++) {
				map[row][col] = input[row].charAt(col) == '#';
			}
		}
		
		Set<Set<String>> squares = new HashSet<>();
		Set<String> square;
		for(int stepx = 0; stepx < map.length; stepx++) {
			for(int stepy = 0; stepy < map.length; stepy++) {
				if(stepx == 0 && stepy ==0) continue;
				for(int row = 0; row + stepx < input.length; row++) {
					for(int col = 0; col + stepy < input[row].length(); col++) {
						try {
						if(map[row][col]) {
							square = new HashSet<String>();
							square.add(row+","+col);
							if(map[row+stepx][col+stepy]) {
								square.add((row+stepx)+","+(col+stepy));
								if(map[row+stepx+stepy][col+stepy-stepx]) {
									square.add((row+stepx+stepy)+","+(col+stepy-stepx));
									if(map[row+stepy][col-stepx]) {
										square.add((row+stepy)+","+(col-stepx));
										squares.add(square);
									}
								}
							}
						}
						}catch(ArrayIndexOutOfBoundsException e) {
							
						}
					}
				}
			}
		}
		return ""+squares.size();
	}
}
