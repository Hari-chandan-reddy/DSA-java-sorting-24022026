package com.sortingforobjects;

import java.util.Comparator;

public class MarksComparator implements Comparator<Student>{
	@Override
	public int compare(Student o1, Student o2) {
		Student currentMarks = o1;
		Student otherMarks = o2;
		
		if(currentMarks.marks < otherMarks.marks) {
			return 1;
		} else if(currentMarks.marks > otherMarks.marks) {
			return -1;
		}
		
		return 0;
	}
}
