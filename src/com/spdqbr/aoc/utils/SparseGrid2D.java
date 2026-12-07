package com.spdqbr.aoc.utils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class SparseGrid2D<T> {
	private Map<Long, Map<Long, T>> grid = new HashMap<Long, Map<Long, T>>();
	private boolean init = false;
	private long minRow, maxRow, minCol, maxCol;
	
	public SparseGrid2D() {
		
	}
	
	private void minMax(long row, long col) {
		if(!init) {
			init = true;
			minRow = row;
			maxRow = row;
			minCol = col;
			maxCol = col;
		}else {
			if( row > maxRow) maxRow = row;
			if( row < minRow) minRow = row;
			if( col > maxCol) maxCol = col;
			if( col < minCol) minCol = col;
		}
	}
	
	public T getInt(Coord2D<Integer> c) {
		return get(new Coord2D<Long>(c.row.longValue(), c.col.longValue()));
	}
	
	public T get(Coord2D<Long> c) {
		return get(c.row, c.col);
	}
	
	public T get(int row, int col) {
		return get((long) row, (long) col);
	}
	
	public T get(long row, long col) {
		minMax(row, col);
		if(!grid.containsKey(row)) {
			return null;
		}
		Map<Long, T> r = grid.get(row);
		if(r == null) return null;
		
		if(!r.containsKey(col)) return null;
		
		return r.get(col);
	}
	
	public void putInt(Coord2D<Integer> c, T val) {
		set(new Coord2D<Long>(c.row.longValue(), c.col.longValue()), val);
	}
	
	public void put(Coord2D<Long> c, T val) {
		set(c, val);
	}
	
	public void set(Coord2D<Long> c, T val) {
		set(c.row, c.col, val);
	}
	
	public void put(long row, long col, T val) {
		set(row, col, val, true);
	}
	
	public void set(long row, long col, T val) {
		set(row, col, val, true);
	}
	
	public boolean put(Coord2D<Long> c, T val, boolean overwrite) {
		return set(c.row, c.col, val, overwrite);
	}
	
	public boolean set(Coord2D<Long> c, T val, boolean overwrite) {
		return set(c.row, c.col, val, overwrite);
	}
	
	public boolean put(long row, long col, T val, boolean overwrite) {
		return set(row, col, val, overwrite);
	}
	
	public boolean set(long row, long col, T val, boolean overwrite) {
		minMax(row, col);
		if(!grid.containsKey(row) || grid.get(row) == null) {
			grid.put(row, new HashMap<Long, T>());
		}
		
		Map<Long, T> r = grid.get(row);
		if(!r.containsKey(col) || r.get(col) == null || overwrite) {
			r.put(col, val);
			return true;
		} 
		return false;
	}
	
	private void minMax() {
		minRow = Long.MAX_VALUE;
		minCol = Long.MAX_VALUE;
		maxRow = Long.MIN_VALUE;
		maxCol = Long.MIN_VALUE;
		for(Long row : grid.keySet()) {
			for(Long col : grid.get(row).keySet()) {
				minMax(row, col);
			}
		}
	}
	
	public boolean isSet(Coord2D<Long> c) {
		return isSet(c.row, c.col);
	}
	
	public boolean isSet(long row, long col) {
		return get(row, col) != null;
	}
	
	public Map<Long, T> removeRow(long row) {
		Map<Long, T> out = grid.remove(row);
		minMax();
		return out;
	}
	
	public Map<Long, T> removeCol(long col) {
		Map<Long, T> out = new HashMap<>();
		for(Long rowNum : grid.keySet()) {
			if(grid.get(rowNum).containsKey(col)) {
				out.put(rowNum, grid.get(rowNum).remove(col));
			}
		}
		minMax();
		return out;
	}
	
	public T remove(Coord2D<Long> c) {
		return remove(c.row, c.col);
	}
	
	public T remove(long row, long col) {
		if(isSet(row,col)) {
			T out = grid.get(row).remove(col);
			minMax();
			return out;
		}
		return null;
	}
	
	/**
	 * if includeEmpty == true:
	 * 012
	 * 7x3
	 * 654
	 * 
	 * corners = even
	 * edges = odd
	 * 
	 * @param row
	 * @param col
	 * @return
	 */
	public List<T> getNeighborValues(long row, long col, boolean includeEmpty) {
		List<T> out = new ArrayList<>();
		List<Coord2D<Long>> n = getNeighborCoords(row, col, includeEmpty); 
		
		for(Coord2D<Long> c : n) {
			out.add(get(c));
		}
		
		return out;
	}
	
	public List<T> getNeighborValues(Coord2D<Long> c, boolean includeEmpty) {
		return getNeighborValues(c.row, c.col, includeEmpty);
	}
	
	public List<T> getNeighborValues(Coord2D<Long> c) {
		return getNeighborValues(c, false);
	}
	
	/**
	 * if includeEmpty == true:
	 * 012
	 * 7x3
	 * 654
	 * 
	 * corners = even
	 * edges = odd
	 * 
	 * @param row
	 * @param col
	 * @return
	 */
	public List<Coord2D<Long>> getNeighborCoords(long row, long col, boolean includeEmpty){
		List<Coord2D<Long>> temp = new ArrayList<>();
		temp.add(new Coord2D<Long>(row-1,col-1));
		temp.add(new Coord2D<Long>(row-1,col));
		temp.add(new Coord2D<Long>(row-1,col+1));
		temp.add(new Coord2D<Long>(row,col+1));
		temp.add(new Coord2D<Long>(row+1,col+1));
		temp.add(new Coord2D<Long>(row+1,col));
		temp.add(new Coord2D<Long>(row+1,col-1));
		temp.add(new Coord2D<Long>(row,col-1));
		
		if(includeEmpty) return temp;
		
		List<Coord2D<Long>> out = new ArrayList<>();
		for(Coord2D<Long> c : temp) {
			if(isSet(c)) {
				out.add(c);
			}
		}
		
		return out;
	}
	
	public List<Coord2D<Long>> getNeighborCoords(Coord2D<Long> c, boolean includeEmpty){
		return getNeighborCoords(c.row, c.col, includeEmpty);
	}
	
	public List<Coord2D<Long>> getNeighborCoords(long row, long col){
		return getNeighborCoords(row, col, false);
	}
	
	public List<Coord2D<Long>> getNeighborCoords(Coord2D<Long> c){
		return getNeighborCoords(c, false);
	}
	
	
	public Map<Long, Map<Long, T>> getGrid(){
		return grid;
	}
	
	public List<Coord2D<Long>> getSetCoords() {
		List<Coord2D<Long>> coords = new ArrayList<>();
		for(long row : grid.keySet()) {
			for(long col : grid.get(row).keySet()) {
				coords.add(new Coord2D<Long>(row, col));
			}
		}
		return coords;
	}
	
	public void printGrid() {
		printGrid(1, '.');
	}
	
	public void printGrid(int trimPad) {
		printGrid(trimPad, '.');
	}
	
	public void printGrid(char emptyChar) {
		printGrid(1, emptyChar);
	}
	
	public void printGrid(int trimPad, char emptyChar) {
		long[] bounds = this.getBounds();
		String s;
		String emptyString = Utils.cPad(""+emptyChar, trimPad);
		for(long row = bounds[0]; row <= bounds[1]; row++) {
			for(long col = bounds[2]; col <= bounds[3]; col++) {
				T i = this.get(row, col);
				if(i == null) {
					System.out.print(emptyString);
				}else {
					s = i.toString();
					if(s.length() > trimPad) s = s.substring(0, trimPad);
					else s = Utils.cPad(s, trimPad);
					System.out.print(s);
				}
			}
			System.out.println();
		}
	}
	
	/**
	 * 
	 * @return { minRow, maxRow, minCol, maxCol }
	 */
	public long[] getBounds() {
		return new long[] {minRow, maxRow, minCol, maxCol};
	}
	
	public Long[] getRowIndexes(){
		Long[] out = new Long[grid.size()];
		grid.keySet().toArray(out);
		return out;
	}
	
	public Long[] getColIndexes(long row) {
		Long[] out = new Long[grid.get(row).size()];
		grid.get(row).keySet().toArray(out);
		return out;
	}
	
	public Coord2D<Long> findVal(T val) {
		Map<Long, T> col;
		for(long i : grid.keySet()) {
			col = grid.get(i);
			for(long j : col.keySet()) {
				if(col.get(j).equals(val)) {
					return new Coord2D<Long>(i, j);
				}
			}
		}
		return null;
	}
}
