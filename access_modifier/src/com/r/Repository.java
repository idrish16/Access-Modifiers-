package com.r;
import com.s.Sample;

public class Repository extends Path{
	private String name = "idrish";
	//private access modifier we can access only in same class
	public static void main(String[] args) {
//		Sample s3 = new Sample();
//		System.out.println(s3.s);
		Repository r1 = new Repository();
		System.out.println(r1.name);
		
		Path p1 = new Path();
		System.out.println(p1.city);
	}	

}
