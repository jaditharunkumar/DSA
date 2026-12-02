package com.dsa;

import java.util.Scanner;

public class LinearSearch {
	
	static int search(int[] arr, int key) {
		for(int i=0; i<arr.length; i++) {
			if(arr[i]==key) {
				return i;
			}
		}
		return -1;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[] arr = {18,15,7,16,22};
		
		System.out.println("Enter A Key Value : ");
		int key = sc.nextInt();
		System.out.println("Key Index value is : "+search(arr,key));
		

	}

}
