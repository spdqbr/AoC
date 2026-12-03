package com.spdqbr.aoc.y2026;
import java.util.ArrayList;
import java.util.List;

import com.spdqbr.aoc.Solution;
import com.spdqbr.aoc.utils.Imaginary;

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
		List<Imaginary> trees = new ArrayList<>();
		for(int row = 0; row < input.length; row++) {
			for(int col = 0; col < input[row].length(); col++) {
				if(input[row].charAt(col) == '#') trees.add(new Imaginary(col, row));
			}
		}
		
		Imaginary vector;
		Imaginary rotate90 = new Imaginary(0,1);
		int count = 0;
		for(int i = 0; i < trees.size(); i++) {
			for(int j = i+1; j < trees.size(); j++) {
				vector = trees.get(j).subtract(trees.get(i));
				if(vector.real <= 0 || vector.imag < 0) continue;
				if(vector.imag != 0) continue;
				vector = vector.mul(rotate90);
				if(trees.contains(trees.get(i).add(vector))
				&& trees.contains(trees.get(j).add(vector))){
					count++;
				}
			}
		}
		
		return ""+count;		
	}
	
	public String part2(String[] input) {
		List<Imaginary> trees = new ArrayList<>();
		for(int row = 0; row < input.length; row++) {
			for(int col = 0; col < input[row].length(); col++) {
				if(input[row].charAt(col) == '#') trees.add(new Imaginary(col, row));
			}
		}
		
		Imaginary vector;
		Imaginary rotate90 = new Imaginary(0,1);
		int count = 0;
		for(int i = 0; i < trees.size(); i++) {
			for(int j = i+1; j < trees.size(); j++) {
				vector = trees.get(j).subtract(trees.get(i));
				if(vector.real <= 0 || vector.imag < 0) continue;
				vector = vector.mul(rotate90);
				if(trees.contains(trees.get(i).add(vector))
				&& trees.contains(trees.get(j).add(vector))){
//					System.out.println(trees.get(i)+", "+trees.get(j));
					count++;
				}
			}
		}
		
		return ""+count;		
	}
}
