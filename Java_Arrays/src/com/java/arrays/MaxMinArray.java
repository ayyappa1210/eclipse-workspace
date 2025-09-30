package com.java.arrays;

public class MaxMinArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {10,2,6,3,7};
		int max=arr[0];
		int min=arr[0];
		
		for(int i=1;i<arr.length;i++) {
			if(arr[i]>max) {
				max=arr[i];
			}
			if(arr[i]<min) {
				min=arr[i];
			}
		}
		System.out.println(max);
		System.out.println(min);

	}

}
