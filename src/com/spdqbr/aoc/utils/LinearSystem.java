package com.spdqbr.aoc.utils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class LinearSystem<T> {
	public List<LinearEquation<T>> system;
	
	public static LinearSystem<String> build(long[][] grid){
		LinearSystem<String> s = new LinearSystem<>();
		Iterator<String> keyIter = Utils.alphaIter();
		List<String> keys = new ArrayList<>();
		
		int max = 0;
		for(long[] eq : grid) {
			if(eq.length > max) max = eq.length;
		}
		
		for(int i = 0; i < max; i++) {
			keys.add(keyIter.next());
		}
		
		LinearEquation<String> eq;
		for(long[] eqVals : grid) {
			eq = new LinearEquation<>();
			for(int i = 0; i < eqVals.length-1; i++) {
				eq.add(keys.get(i), eqVals[i]);
			}
			eq.setResult(eqVals[eqVals.length-1]);
			s.addEquation(eq);
		}
		
		return s;
	}
	
	public LinearSystem() {
		this.system = new ArrayList<LinearEquation<T>>();
	}
	
	public LinearSystem(List<LinearEquation<T>> system) {
		this.system = system;
	}
	
	public void addEquation(LinearEquation<T> eq) {
		system.add(eq);
	}
	
	public LinearEquation<T> getEquation(int i){
		return system.get(i);
	}
	
	public LinearEquation<T> removeEquation(int i){
		return system.remove(i);
	}
	
	public Set<T> getParams(){
		Set<T> keys = new HashSet<>();
		for(LinearEquation<T> eq : system) keys.addAll(eq.getParams());
		
		return keys;
	}
	
	public List<T> getSortedParams(){
		Set<T> keys = getParams();
		List<T> sorted = new ArrayList<T>();
		sorted.addAll(keys);
		Collections.sort(sorted, new Comparator<T>() {
			@SuppressWarnings({ "rawtypes", "unchecked" })
			@Override
			public int compare(T o1, T o2) {
				if(o1 instanceof Comparable) {
					return ((Comparable)o1).compareTo((Comparable)o2);
				}
				return o1.toString().compareTo(o2.toString());
			}
		});
		
		return sorted;
	}
	
	@Override
	public String toString() {
		List<T> params = getSortedParams();
		Map<T, Integer> maxLengths = new HashMap<>();
		for(T k : params) {
			maxLengths.put(k, k.toString().length());
		}
		int len;
		int resultMaxLen = 0;
		for(LinearEquation<T> eq : system) {
			for(T k : eq.getParams()) {
				len = eq.get(k).toString().length();
				if(len > maxLengths.get(k)) {
					maxLengths.put(k, len);
				}
			}
			len = eq.getResult().toString().length();
			if(len > resultMaxLen) resultMaxLen = len;
		}
		
		StringBuilder sb = new StringBuilder();
		for(T k : params) {
			sb.append(Utils.cPad(k.toString(), maxLengths.get(k)+2));
		}
		sb.append(Utils.cPad("=", resultMaxLen+2));
		sb.append("\n");
		for(LinearEquation<T> eq : system) {
			for(T k : params) {
				sb.append(Utils.cPad(eq.get(k).toString(), maxLengths.get(k)+2));
			}
			sb.append(Utils.cPad(eq.getResult().toString(), resultMaxLen+2));
			sb.append("\n");
		}
		
		
		return sb.toString();
	}
	
	public void reducedRowEchelon() {

        if (system == null || system.isEmpty()) return;

        List<T> vars = getSortedParams();

        int nRows = system.size();
        int r = 0;

        LinearEquation<T> currentRow;
        
        for (T var : vars) {
            if (r >= nRows) break;
            
            int pivotRow = -1;
            for (int i = r; i < nRows; i++) {
                if (!system.get(i).get(var).equals(Fraction.ZERO)) {
                	pivotRow = i;
                	break;
                }
            }

            if (pivotRow == -1) continue;
            Collections.swap(system, r, pivotRow);
            currentRow = system.get(r);

            Fraction pivotVal = currentRow.get(var);
            for (Map.Entry<T, Fraction> e : new HashSet<>(currentRow.equation.entrySet())) {
                T key = e.getKey();
                Fraction v   = e.getValue().divide(pivotVal);
                if (v.equals(Fraction.ZERO))
                	currentRow.remove(key);
                else
                	currentRow.add(key, v);
            }
            currentRow.setResult(currentRow.getResult().divide(pivotVal));

            for (int i = 0; i < nRows; i++) {
                if (i == r) continue;
                
                LinearEquation<T> target = system.get(i);
                Fraction factor = target.get(var);
                
                if (factor.equals(Fraction.ZERO)) continue;

                for (Map.Entry<T, Fraction> e : currentRow.equation.entrySet()) {
                    T key = e.getKey();
                    Fraction v = target.get(key).subtract(factor.multiply(e.getValue()));
                    if (v.equals(Fraction.ZERO))
                        target.remove(key);
                    else
                        target.add(key, v);
                }
                target.setResult(target.getResult().subtract(factor.multiply(currentRow.getResult())));
            }
            r++;
        }
    }
	
}
