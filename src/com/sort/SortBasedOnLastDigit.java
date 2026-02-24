package com.sort;

public class SortBasedOnLastDigit {
	public static void array(int arr[]) {
		for(int x:arr) {
			System.out.println(x);
		}
	}
	public static void main(String [] args) {
		int arr[]= {23,89,12,1,8};
		System.out.println("befor sorting");
		array(arr);
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr.length-1-i;j++) {
				int last1=arr[j]%10;
				int last2=arr[j+1]%10;
				if(last1>last2|| (last1==last2)&&arr[j]>arr[j+1]) {
					int temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
				}
				
				
			}
			
		}
		System.out.println("\nafter sorting:");
		array(arr);
	}
}
