package com.spdqbr.aoc.y2026;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import com.spdqbr.aoc.Solution;
import com.spdqbr.aoc.utils.Fraction;
import com.spdqbr.aoc.utils.LinearEquation;
import com.spdqbr.aoc.utils.LinearSystem;
import com.spdqbr.aoc.utils.Pair;

public class Day07 extends Solution {
	public static final int day = 7;
	public static final int year = 2026;
	
	public static void main(String[] args) {
//		DEBUG = true;
		(new Day07()).main(year, day, 0);
		(new Day07()).main(year, day, 1);
		DEBUG = true;
		(new Day07()).main(year, day, 2);
		DEBUG = false;
		(new Day07()).main(year, day, 3);
	}
	
	public void add(Map<Long, Map<Long, Set<String>>> grid, long row, long col, String val) {
		if(!grid.containsKey(row)) {
			grid.put(row, new HashMap<Long, Set<String>>());
		}
		if(!grid.get(row).containsKey(col)) {
			grid.get(row).put(col, new HashSet<String>());
		}
		
		grid.get(row).get(col).add(val);
	}
	
	public Pair<Long, Long> findVal(Map<Long, Map<Long, Set<String>>> grid, String val){
		Map<Long, Set<String>> col;
		for(long i : grid.keySet()) {
			col = grid.get(i);
			for(long j : col.keySet()) {
				if(col.get(j).contains(val)) {
					return new Pair<Long, Long>(i, j);
				}
			}
		}
		return null;
	}
	
	public String part1(String[] input) {
		ArrayList<String> instructions = new ArrayList<>();
		ArrayList<String> newInstructions = new ArrayList<>();
		
		instructions.addAll(Arrays.asList(input));
		
		Map<Long, Map<Long, Set<String>>> grid = new HashMap<Long, Map<Long, Set<String>>>();
		String[] data, coords;
		String val, x1, x2;
		Pair<Long,Long> location1, location2;
		long row, col;
		while(findVal(grid, "SHOVEL") == null) {
			for(String s : instructions) {
				data = s.split(" ");
				val = data[0];
				if(s.contains("is at")) {
					coords = data[3].split(",");
					row = Long.parseLong(coords[0]);
					col = Long.parseLong(coords[1]);
				
					add(grid, row, col, val);
				}else if(s.contains(" from ")) {
					coords = data[2].split(",");
					x1 = data[4];
					if((location2 = findVal(grid, x1)) != null) {
						location1 = new Pair<Long, Long>(Long.parseLong(coords[0]), Long.parseLong(coords[1]));
						add(grid, location1.left + location2.left, location1.right + location2.right, val);
					}else {
						newInstructions.add(s);
					}
				}else if(s.contains(" between ")) {
					val = data[0];
					x1 = data[3];
					x2 = data[5];
					if((location1 = findVal(grid, x1)) != null && (location2 = findVal(grid, x2)) != null){
						row = (long)(Math.abs(location1.left - location2.left))/2+Math.min(location1.left, location2.left);
						col = (long)(Math.abs(location1.right - location2.right))/2+Math.min(location1.right, location2.right);
						add(grid, row,  col, val);
					}else {
						newInstructions.add(s);
					}
				}
			}
			instructions.clear();
			instructions.addAll(newInstructions);
			newInstructions.clear();
		}
		
		return ""+findVal(grid, "SHOVEL").toString().replaceAll("[\\(\\) ]","");
	}
	
	public String part2(String[] input) {
		LinearSystem<String> systemRow = new LinearSystem<>();
		LinearSystem<String> systemCol = new LinearSystem<>();
		LinearEquation<String> eq;
		
		String[] data, coords;
		String val, x1, x2;
		long row, col;
		for(String s : input) {
			data = s.split(" ");
			val = data[0];
			if(s.contains("is at")) {
				coords = data[3].split(",");
				row = Long.parseLong(coords[0]);
				col = Long.parseLong(coords[1]);
				eq = new LinearEquation<>();
				eq.add(val, 1);
				eq.setResult(row);
				systemRow.addEquation(eq);
				
				eq = new LinearEquation<>();
				eq.add(val, 1);
				eq.setResult(col);
				systemCol.addEquation(eq);
			}else if(s.contains(" from ")) {
				coords = data[2].split(",");
				x1 = data[4];
				eq = new LinearEquation<>();
				eq.add(val, 1);
				eq.add(x1, -1);
				eq.setResult(Long.parseLong(coords[0]));
				systemRow.addEquation(eq);
				
				eq = new LinearEquation<>();
				eq.add(val, 1);
				eq.add(x1, -1);
				eq.setResult(Long.parseLong(coords[1]));
				systemCol.addEquation(eq);
			}else if(s.contains(" between ")) {
				val = data[0];
				x1 = data[3];
				x2 = data[5];
				
				eq = new LinearEquation<>();
				eq.add(val, 1);
				eq.add(x1, new Fraction(-1, 2));
				eq.add(x2, new Fraction(-1, 2));
				eq.setResult(0);
				systemRow.addEquation(eq);
				
				eq = new LinearEquation<>();
				eq.add(val, 1);
				eq.add(x1, new Fraction(-1, 2));
				eq.add(x2, new Fraction(-1, 2));
				eq.setResult(0);
				systemCol.addEquation(eq);
			}
		}
		
		if(DEBUG) {
			System.out.println(systemRow);
			System.out.println("***");
			System.out.println(systemCol);
		}
		
		systemRow.reducedRowEchelon();
		systemCol.reducedRowEchelon();
		
		if(DEBUG) {
			System.out.println("");
			System.out.println(systemRow);
			System.out.println("***");
			System.out.println(systemCol);
		}
		
		Fraction r = null, c = null;
		for(LinearEquation<String> leq : systemRow.system) {
			if(leq.get("X").equals(Fraction.ONE)) {
				r = leq.getResult();
				break;
			}
		}
		for(LinearEquation<String> leq : systemCol.system) {
			if(leq.get("X").equals(Fraction.ONE)) {
				c = leq.getResult();
				break;
			}
		}
		return r+","+c;
	}
}
