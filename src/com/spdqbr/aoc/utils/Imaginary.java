package com.spdqbr.aoc.utils;

import java.util.Objects;

public class Imaginary {
	public int real;
	public int imag;
	
	public Imaginary(int real) {
		this(real, 0);
	}
	
	public Imaginary(int real, int imag) {
		this.real = real;
		this.imag = imag;
	}
	
	public Imaginary add(int real) {
		return this.add(real, 0);
	}
	
	public Imaginary add(int real, int imag) {
		return this.add(new Imaginary(real, imag));
	}
	
	public Imaginary add(Imaginary that) {
		return new Imaginary(this.real + that.real, this.imag + that.imag);
	}
	
	public Imaginary subtract(int real) {
		return this.subtract(real, 0);
	}
	
	public Imaginary subtract(int real, int imag) {
		return this.add(new Imaginary(real, imag));
	}
	
	public Imaginary subtract(Imaginary that) {
		return new Imaginary(this.real - that.real, this.imag - that.imag);
	}
	
	public Imaginary mul(int real) {
		return new Imaginary(this.real * real, this.imag * real);
	}
	
	public Imaginary mul(int real, int imag) {
		return this.mul(new Imaginary(real, imag));
	}
	
	public Imaginary mul(Imaginary that) {
		// (a + bi) * (c + di)
		// a*c + a*d*i + b*c*i - b*d
		// a*c - b*d + (a*d + b*c)i
		
		return new Imaginary((this.real*that.real - this.imag * that.imag), (this.real*that.imag + this.imag*that.real));
	}
	
	@Override
	public String toString() {
		return this.real+" + "+this.imag+"i";
	}
	
	@Override
	public boolean equals(Object that) {
		if(that instanceof Imaginary){
			Imaginary i = (Imaginary)that;
			return this.real == i.real && this.imag == i.imag;
		}
		return false;
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(real, imag);
	}
}
