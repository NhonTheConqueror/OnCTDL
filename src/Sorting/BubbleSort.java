package Sorting;

import java.util.Arrays;

public class BubbleSort {
	public BubbleSort() {
		// TODO Auto-generated constructor stub
	}
	
	private static void swap(int[] arr, int a,int b) {
		int temp = arr[a];
		arr[a] = arr[b];
		arr[b] = temp;
		return;
	}
	
	public static void Sorting(int[] arr) {
		int n=arr.length;
		if(n<=1) return;
		
		for(int i=0; i<n-1; i++) {
			boolean rised = false;
			for(int j=0; j<n-i-1; i++) {
				if(arr[j]>arr[j++]) {
					rised = true;
					swap(arr,j,j++);
				}
			}
			if(!rised) return; //khong co bubble nao noi len nua
		}
	}
	
	public static void main(String[] args) {
		int[] arr = {3,1,2,0};
		BubbleSort.Sorting(arr);
		System.out.println(Arrays.toString(arr));
	}
}
