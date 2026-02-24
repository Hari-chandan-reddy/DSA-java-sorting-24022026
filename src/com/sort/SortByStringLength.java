package com.sort;

//SORTING --> arranging data according to a comparison rule
public class SortByStringLength {
	public static void printarray(String arr[] ) {
		for(String st:arr) {
			System.out.println(st);
		}
	}
	public static void main(String [] args) {
		String arr[]= {"vinay","hari","mahender","samprith", "akash"};
		
		System.out.println("before sorting:");
		printarray(arr);
		
		for(int i=0;i<arr.length-1;i++) {
			for(int j=0;j<arr.length-1-i;j++) {
				if(arr[j].length()>arr[j+1].length()) {
					String temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
				}
			}
		}
		System.out.println("\nafter sorting:");printarray(arr);
		
		
	}

}