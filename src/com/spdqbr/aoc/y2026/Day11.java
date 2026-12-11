package com.spdqbr.aoc.y2026;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.spdqbr.aoc.Solution;
import com.spdqbr.aoc.utils.BigMathUtils;
import com.spdqbr.aoc.utils.Pair;

public class Day11 extends Solution {
	public static final int day = 11;
	public static final int year = 2026;
	
	public static void main(String[] args) {
//		DEBUG = true;
		(new Day11()).main(year, day, 0);
		(new Day11()).main(year, day, 1);
		(new Day11()).main(year, day, 2);
		(new Day11()).main(year, day, 3);
	}
	
	public long calcSmall(long acc, String s) {
		String[] data = s.split(" - ");
		if(data.length == 2) {
			if(data[0].equals("acc")) {
				return - Long.parseLong(data[1].trim());
			}else {
				return Long.parseLong(data[0].trim()) - acc;
			}
		}else{
			data = data[0].split(" \\+ ");
			if(data[0].equals("acc")) {
				return acc + Long.parseLong(data[1].trim());
			}else {
				return Long.parseLong(data[0].trim()) + acc;
			}					
		}
	}
	
	public long calcBig(long acc, String s) {
		String[] data = s.split("( = | if acc )");
		if(data.length == 2) {
			return calcSmall(acc, data[1].trim());
		}else if(data.length == 3) {
			long val = calcSmall(acc, data[1].trim());
			data = data[2].split("<");
			if(data.length == 2) {
				if(acc < Long.parseLong(data[1].trim())) {
					return val;
				}
			}else {
				data = data[0].split(">");
				if(acc > Long.parseLong(data[1].trim())) {
					return val;
				}
			}
		}
		return acc;
	}
	
	public String part1(String[] input) {
		long target = 2026;
		long acc = target;
		for(int i = 0; i < input.length; i++) {
			acc = calcBig(acc, input[i]);
		}
		return ""+acc;
	}
	
	public static void printCount(Map<Pair<BigInteger, BigInteger>, Long> c) {
		List<Pair<BigInteger, BigInteger>> keys = new ArrayList<>();
		keys.addAll(c.keySet());
		keys.sort(new Comparator<Pair<BigInteger, BigInteger>>() {

			@Override
			public int compare(Pair<BigInteger, BigInteger> o1, Pair<BigInteger, BigInteger> o2) {
				return c.get(o1).compareTo(c.get(o2));
			}
			
		});
		
		for(Pair<BigInteger, BigInteger> key : keys) {
			System.out.println(c.get(key)+", "+key);
		}
	}
	
	public static Pattern extract = Pattern.compile("acc = ([-ac0-9]+) ([-+]) ([-ac0-9]+)( if acc ([<>]) ([-ac0-9]+))?");
	public String part2(String[] input) {
		Map<Pair<BigInteger, BigInteger>, Long> count = new HashMap<>();
		Map<Pair<BigInteger, BigInteger>, Long> newCount = new HashMap<>();
		Pair<BigInteger, BigInteger> insideoOfLimit, outsideOfLimit;
		count.put(new Pair<BigInteger, BigInteger>(BigInteger.valueOf(Long.MIN_VALUE), BigInteger.valueOf(Long.MAX_VALUE)), 1L);
		Matcher m;
		BigInteger target = new BigInteger("2026");
		BigInteger limit, a; 
		for(int i = 0; i < input.length; i++) {
			m = extract.matcher(input[i]);
			m.find();

			for(Pair<BigInteger, BigInteger> range : count.keySet()) {
				outsideOfLimit = null;
				insideoOfLimit = null;
				long curCount = count.get(range);
				if(m.group(6) == null) {
					insideoOfLimit = range;
				} else {
					limit = new BigInteger(m.group(6));
					if(m.group(5).equals("<")) {
						a = BigMathUtils.min(range.right, limit.subtract(BigInteger.ONE));
						if(range.left.compareTo(a) <= 0) {
							insideoOfLimit = new Pair<BigInteger, BigInteger>(range.left, a);
						}
						a = BigMathUtils.max(range.left, limit);
						if(a.compareTo(range.right) <= 0) {
							outsideOfLimit = new Pair<BigInteger, BigInteger>(a, range.right);
						}
					} else {
						a = BigMathUtils.max(range.left, limit.add(BigInteger.ONE));
						if(a.compareTo(range.right) <= 0) {
							insideoOfLimit = new Pair<BigInteger, BigInteger>(a, range.right);
						}
						a = BigMathUtils.min(range.right, limit);
						if(range.left.compareTo(a) <= 0) {
							outsideOfLimit = new Pair<BigInteger, BigInteger>(range.left, a);
						}
					}
				}
				if(outsideOfLimit != null && outsideOfLimit.left.compareTo(outsideOfLimit.right) <= 0) {
					if(!newCount.containsKey(outsideOfLimit)) {
						newCount.put(outsideOfLimit, 0L);
					}
					newCount.put(outsideOfLimit, newCount.get(outsideOfLimit)+curCount);
				}
				if(insideoOfLimit != null && insideoOfLimit.left.compareTo(insideoOfLimit.right) <= 0) {
					// input format is always (acc + x) or (x - acc)
					if(m.group(1).equals("acc")) {
						a = new BigInteger(m.group(3));
						insideoOfLimit = new Pair<BigInteger, BigInteger>(insideoOfLimit.left.add(a), insideoOfLimit.right.add(a));
					}else {
						a = new BigInteger(m.group(1));
						insideoOfLimit = new Pair<BigInteger, BigInteger>(a.subtract(insideoOfLimit.right), a.subtract(insideoOfLimit.left));
					}
					if(!newCount.containsKey(insideoOfLimit)) {
						newCount.put(insideoOfLimit, 0L);
					}
					newCount.put(insideoOfLimit, newCount.get(insideoOfLimit)+curCount);
				}
			}
			count.clear();
			for(Pair<BigInteger, BigInteger> r : newCount.keySet()) {
				count.put(r, newCount.get(r));
			}
			newCount.clear();
			if(DEBUG) {
				System.out.println("***** "+i+" *****");
				printCount(count);
				System.out.println("");
			}
		}
		long sum = 0;
		for(Pair<BigInteger, BigInteger> r : count.keySet()) {
			if(r.left.compareTo(target) <= 0 || target.compareTo(r.right) >= 0) {
				sum += count.get(r);
			}
		}
		return ""+sum;
	}
}
