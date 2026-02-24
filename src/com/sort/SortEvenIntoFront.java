package com.sort;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SortEvenIntoFront {
	public static void array(int arr[]) {
		for(int x:arr) {
			System.out.println(x);
		}
	}
	public static void main(String [] args) {
		int arr[]= {11,9,32,24,4,21,18};
		
		System.out.println("before sorting:");
		array(arr);
		List<Integer> evens = new ArrayList<>();
        List<Integer> odds = new ArrayList<>();

        // Separate evens and odds
        for (int num : arr) {
            if (num % 2 == 0) {
                evens.add(num);
            } else {
                odds.add(num);
            }
        }

        // Sort only evens
        Collections.sort(evens);

        // Merge back into array
        int index = 0;

        for (int num : evens) {
            arr[index++] = num;
        }

        for (int num : odds) {
            arr[index++] = num;
        }
		System.out.println("\nafter sorting:");array(arr);
		
	}
}
