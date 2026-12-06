package Sorting;

import java.util.Arrays;

public class MergeSort {

	public MergeSort() {
		// TODO Auto-generated constructor stub
	}
	
	private static void swap(int[] arr, int a, int b) {
		int temp = arr[a];
		arr[a] = arr[b];
		arr[b] = temp;
	}
	
	private static int[] merge(int[] leftHalf, int[] rightHalf) {		
		int[] ans = new int[leftHalf.length + rightHalf.length];
		
		int cur=0, l=0, r=0;
		
		while(l<leftHalf.length && r<rightHalf.length) {
			if(leftHalf[l] <= rightHalf[r]) {
				ans[cur++] = leftHalf[l++];
			}
			else ans[cur++] = rightHalf[r++];			
		}
		while(l<leftHalf.length) ans[cur++] = leftHalf[l++];
		while(r<rightHalf.length) ans[cur++] = rightHalf[r++];
		
		return ans;
		
	}
	
	public static int[] mergeSort(int[] arr) {
		int n=arr.length;
		if(n<=1) return arr;
		
		int mid = n/2;
		int[] leftHalf = mergeSort(Arrays.copyOfRange(arr, 0, mid));
		int[] rightHalf = mergeSort(Arrays.copyOfRange(arr, mid, n));
		
		return merge(leftHalf, rightHalf);
		
	}
	
	
	
}
