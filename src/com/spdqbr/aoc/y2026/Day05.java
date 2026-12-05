package com.spdqbr.aoc.y2026;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.spdqbr.aoc.Solution;
import com.spdqbr.aoc.utils.MathUtils;

public class Day05 extends Solution {
	public static final int day = 5;
	public static final int year = 2026;

	public static void main(String[] args) {
//		DEBUG = true;
		(new Day05()).main(year, day, 0);
		(new Day05()).main(year, day, 1);
		(new Day05()).main(year, day, 2);
		(new Day05()).main(year, day, 3);
	}
	
	public static BigInteger LIMIT = new BigInteger("9999");

	public static Pattern append = Pattern.compile("^([0-9])$");
	public static Pattern mul = Pattern.compile("^\\*([0-9])$");
	public static Pattern div = Pattern.compile("^/([0-9])$");
	public static Pattern replace = Pattern.compile("^([0-9])-\\>([0-9])$");

	public static BigInteger eval(BigInteger display, String command) {
		Matcher m;
		BigInteger b = display;
		if (command.equals("bksp")) {
			String s = display.toString();
			s = s.substring(0, s.length() - 1);
			b = new BigInteger(s);
		} else if (command.equals("oct")) {
			b = new BigInteger(display.toString(8));
		} else if ((m = append.matcher(command)).matches()) {
			String s = display.toString();
			s += m.group();
			b = new BigInteger(s);
		} else if ((m = mul.matcher(command)).matches()) {
			b = display.multiply(new BigInteger(m.group(1)));
		} else if ((m = div.matcher(command)).matches()) {
			b = display.divide(new BigInteger(m.group(1)));
		} else if ((m = replace.matcher(command)).matches()) {
			String s = display.toString();
			s = s.replaceAll(m.group(1), m.group(2));
			b = new BigInteger(s);
		}
		if(b.compareTo(LIMIT) > 0) {
			return display;
		}
		return b;
	}

	public String part1(String[] input) {
		int presses = 3;

		String[] commands = input[0].replaceAll("[\\]\\[]", "").split(" ");
		

		ArrayList<ArrayList<Object>> patterns = MathUtils.combinations(commands, presses, true);
		
		Set<BigInteger> reachables = new HashSet<>();
		for (List<Object> pattern : patterns) {
			BigInteger display = BigInteger.ZERO;
			boolean valid = true;
			for (Object o : pattern) {
				try {
					display = eval(display, (String) o);
				} catch (Exception e) {
					valid = false;
					break;
				}
			}
			if (valid)
				reachables.add(display);
		}

		BigInteger sum = BigInteger.ZERO;
		for (BigInteger i : reachables) {
			sum = sum.add(i);
		}

		return "" + sum;
	}

	public String part2(String[] input) {
		String[] commands = input[0].replaceAll("[\\]\\[]", "").split(" ");
		
		Set<BigInteger> knownNumbers = new HashSet<>();
		knownNumbers.add(BigInteger.ZERO);
		
		Set<BigInteger> newNumbers = new HashSet<>();
		newNumbers.add(BigInteger.ZERO);
		BigInteger m;
		while(newNumbers.size() != 0) {
			newNumbers.clear();
			for(String c : commands) {
				for(BigInteger n : knownNumbers) {
					try {
						m = eval(n, c);
						if(!knownNumbers.contains(m)) {
							newNumbers.add(m);
						}
					}catch(Exception e) {}
				}
			}
			knownNumbers.addAll(newNumbers);
		}
		
		BigInteger sum = BigInteger.ZERO;
		for(BigInteger n : knownNumbers) {
			sum = sum.add(n);
		}
		return ""+sum;
	}
}
