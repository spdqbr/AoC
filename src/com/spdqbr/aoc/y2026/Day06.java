package com.spdqbr.aoc.y2026;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.spdqbr.aoc.Solution;
import com.spdqbr.aoc.utils.Pair;

public class Day06 extends Solution {
	public static final int day = 6;
	public static final int year = 2026;
	
	public static void main(String[] args) {
//		DEBUG = true;
		(new Day06()).main(year, day, 0);
		(new Day06()).main(year, day, 1);
		(new Day06()).main(year, day, 2);
		(new Day06()).main(year, day, 3);
	}
	
	public String part1(String[] input) {
		Map<String, Set<String>> circuit = new HashMap<>();
		String[] data;
		for(int i = 0; i < input.length; i++) {
			data = input[i].split("-");
			if(!circuit.containsKey(data[0])) {
				circuit.put(data[0], new HashSet<String>());
			}
			for(String s : data[1].split(",")) {
				circuit.get(data[0]).add(s);
				if(!circuit.containsKey(s)) {
					circuit.put(s, new HashSet<String>());
				}
				circuit.get(s).add(data[0]);
			}
		}
		
		Map<String, Integer> neighborCount = new HashMap<>();
		for(String k : circuit.keySet()) {
			neighborCount.put(k, circuit.get(k).size());
		}
		Set<String> outerLayer = new HashSet<>();
		for(String k : circuit.keySet()) {
			if(neighborCount.get(k) < 4) {
				outerLayer.add(k);
			}
		}
		
		Set<String> seen = new HashSet<>();
		seen.addAll(outerLayer);
		
		Set<String> nextLayer = new HashSet<>();
		while(outerLayer.size() > 1) {
			nextLayer.clear();
			for(String k : outerLayer) {
				for(String n : circuit.get(k)) {
					neighborCount.put(n, neighborCount.get(n)-1);
					if(!seen.contains(n) && neighborCount.get(n) < 4) {
						nextLayer.add(n);
						seen.add(n);
					}
				}
			}
			outerLayer.clear();
			outerLayer.addAll(nextLayer);
		}
		return ""+outerLayer;
	}
	
	public static Map<String, Integer> getDistancesFrom(String start, Map<String, Set<String>> circuit){
		Map<String, Integer> dist = new HashMap<>();
		dist.put(start, 0);
		
		List<String> toCheck = new ArrayList<>();
		toCheck.add(start);
		while(toCheck.size() > 0) {
			String currentNode = toCheck.remove(0);
			for(String nextNode : circuit.get(currentNode)) {
				if(!dist.containsKey(nextNode)) {
					toCheck.add(nextNode);
					dist.put(nextNode, dist.get(currentNode)+1);
				}
			}
		}
		return dist;
	}
	public static String[][] buildGrid(Map<String, Set<String>> circuit){
		return buildGrid(circuit, 0, true);
	}
	
	public static String[][] buildGrid(Map<String, Set<String>> circuit, int corner1Choice, boolean corner2Choice){
		int size = (int)Math.sqrt(circuit.size());
		String[][] grid = new String[size][size];

		List<String> corners = new ArrayList<>();
		for(String s : circuit.keySet()) {
			if(circuit.get(s).size() == 2) {
				corners.add(s);
			}
		}
		
		Map<String, Integer> cornerDistances1 = getDistancesFrom(corners.get(corner1Choice), circuit);
		Map<String, Integer> cornerDistances2 = null;
		for(int i = 0; i < corners.size(); i++) {
			if(i == corner1Choice) continue;
			if(cornerDistances1.get(corners.get(i)) == size -1) {
				if(corner2Choice) {
					cornerDistances2 = getDistancesFrom(corners.get(i), circuit);
					break;
				}
				corner2Choice = true;
			}
		}
		
		for(String s : circuit.keySet()) {
			int dist1 = cornerDistances1.get(s);
			int dist2 = cornerDistances2.get(s);
			grid[(dist1 + dist2 - size + 1)/2][(dist1-dist2+size-1)/2] = s;
		}
		
		return grid;
	}
	
	public static Pair<Integer, Integer> findCoord(String target, String[][] grid){
		for(int row = 0; row < grid.length; row++) {
			for(int col = 0; col < grid[row].length; col++) {
				if(grid[row][col].equals(target)) {
					return new Pair<Integer, Integer>(row, col);
				}
			}
		}
		return null;
	}
	
	public static Pair<Integer, Integer> findOffsetCoord(String target, String[][] grid, Pair<Integer, Integer> oneCoord){
		Pair<Integer, Integer> trueOneCoord = findCoord("1", grid);
		Pair<Integer, Integer> offset = new Pair<>(oneCoord.left - trueOneCoord.left, oneCoord.right - trueOneCoord.right);
		
		Pair<Integer, Integer> trueCoord = findCoord(target, grid);
		return new Pair<Integer, Integer>(trueCoord.left + offset.left, trueCoord.right+offset.right);
	}
	
	public String part2(String[] input) {
		Map<String, Set<String>> circuit = new HashMap<>();
		String[] data;
		for(int i = 0; i < input.length; i++) {
			data = input[i].split("-");
			if(!circuit.containsKey(data[0])) {
				circuit.put(data[0], new HashSet<String>());
			}
			for(String s : data[1].split(",")) {
				circuit.get(data[0]).add(s);
				if(!circuit.containsKey(s)) {
					circuit.put(s, new HashSet<String>());
				}
				circuit.get(s).add(data[0]);
			}
		}
		
		Map<String, Pair<Integer, Integer>> givens = new HashMap<>();
		String targetID = "2026";
		if(input.length < 10) {
			givens.put("1", new Pair<Integer, Integer>(11, 20));
			givens.put("2", new Pair<Integer, Integer>(10, 22));
			givens.put("3", new Pair<Integer, Integer>(12, 20));
			targetID = "7";
		}else {
			givens.put("1", new Pair<Integer, Integer>(47, 30));
			givens.put("2", new Pair<Integer, Integer>(29, 59));
			givens.put("3", new Pair<Integer, Integer>(56, 35));
		}
		
		for(int i = 0; i < 4; i++) {
			for(int j = 0; j < 2; j++) {
				String[][] grid = buildGrid(circuit,i, j==0);
				if(findOffsetCoord("2", grid, givens.get("1")).equals(givens.get("2"))) {
					if(findOffsetCoord("3", grid, givens.get("1")).equals(givens.get("3"))) {
						if(DEBUG) {
							for(int k = 0; k < grid.length; k++) {
								System.out.println(Arrays.toString(grid[k]));
							}
						}
						return findOffsetCoord(targetID, grid, givens.get("1")).toString().replaceAll("[\\( \\)]","");
					}
				}
			}
		}
		
		return "no solution found";
	}
}
