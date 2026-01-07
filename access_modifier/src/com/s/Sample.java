package com.s;

import com.r.Path;

public class Sample {
	int s = 10;
//default : we can access it in same class,
//	different class in same package
	public static void main(String[] args) {
		
		Sample s1 = new Sample();
		System.out.println(s1.s);
//		Path p1 = new Path();
//		System.out.println(p1.city);
	}

}
