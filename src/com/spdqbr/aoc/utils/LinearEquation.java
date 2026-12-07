package com.spdqbr.aoc.utils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class LinearEquation<T> {
	public Map<T, Fraction> equation;
	public Fraction result;
	
	public LinearEquation() {
		equation = new HashMap<T, Fraction>();
		result = null;
	}
	
	public void add(T param, long val) {
		add(param, new Fraction(val));
	}
	
	public void add(T param, Fraction val) {
		equation.put(param, val);
	}
	
	public Fraction getParam(T param) {
		return equation.getOrDefault(param, Fraction.ZERO);
	}
	
	public Fraction get(T param) {
		return getParam(param);
	}
	
	public void setResult(long val) {
		setResult(new Fraction(val));
	}
	
	public void setResult(Fraction val) {
		result = val;
	}
	
	public Fraction getResult() {
		return result;
	}
	
	private void prune() {
		Map<T, Fraction> setKeys = new HashMap<T, Fraction>();
		for(T key : equation.keySet()) {
			if(!get(key).equals(Fraction.ZERO)) {
				setKeys.put(key, get(key));
			}
		}
		equation.clear();
		equation.putAll(setKeys);
	}
	
	public void remove(T param) {
		equation.remove(param);
	}
	
	public void add(LinearEquation<T> e) {
		for(T k : e.equation.keySet()) {
			equation.put(k, this.getParam(k).add(e.getParam(k)));
		}
		result = result.add(e.result);
		prune();
	}
	
	public void subtract(LinearEquation<T> e) {
		for(T k : e.equation.keySet()) {
			equation.put(k, this.getParam(k).subtract(e.getParam(k)));
		}
		result = result.subtract(e.result);
		prune();
	}
	
	public void multiply(Fraction f) {
		for(T k : equation.keySet()) {
			equation.put(k, equation.get(k).multiply(f));
		}
		
		result = result.multiply(f);
		prune();
	}
	
	public void divide(Fraction f) {
		for(T k : equation.keySet()) {
			equation.put(k, equation.get(k).divide(f));
		}
		
		result = result.divide(f);
		prune();
	}
	
	public Set<T> getParams(){
		return equation.keySet();
	}
	
	public List<T> getSortedParams(){
		List<T> keys = new ArrayList<>();
		keys.addAll(equation.keySet());
		Collections.sort(keys, new Comparator<T>() {
			@SuppressWarnings({ "rawtypes", "unchecked" })
			@Override
			public int compare(T o1, T o2) {
				if(o1 instanceof Comparable) {
					return ((Comparable)o1).compareTo((Comparable)o2);
				}
				return o1.toString().compareTo(o2.toString());
			}
			
		});
		
		return keys;
	}
	
	@Override
	public String toString() {
		List<String> keyStrings = equation.keySet().stream().map(k -> k.toString()).sorted().collect(Collectors.toList());
		Collections.sort(keyStrings);

		StringBuilder sb = new StringBuilder();
		String k;
		for(int i = 0; i < keyStrings.size(); i++) {
			k = keyStrings.get(i);
			if(i != 0) {
				sb.append(" + ");
			}
			sb.append(equation.get(k));
			sb.append(" * ");
			sb.append(k);
		}
		sb.append(" = ");
		sb.append(result);
		return sb.toString();
	}
}
