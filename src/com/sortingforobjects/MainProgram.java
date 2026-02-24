package com.sortingforobjects;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MainProgram{
	
	public static void main(String[] args) {
		Student s1 = new Student("rohit", 72);
		Student s2 = new Student("hari", 57);
		Student s3 = new Student("dhoni", 69);
		Student s4 = new Student("virat", 91);
		Student s5 = new Student("abde", 87);
		
		List<Student> list = new ArrayList<Student>();
		
		list.add(s1);
		list.add(s2);
		list.add(s3);
		list.add(s4);
		list.add(s5);
		
		Collections.sort(list, new MarksComparator());
		
		for(Student student: list) {
			System.out.println("Product ID: " + student.name);
			System.out.println("Product Name: " + student.marks);
			System.out.println();
		}
	}

}
