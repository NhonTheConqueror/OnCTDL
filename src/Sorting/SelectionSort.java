package Sorting;

public class SelectionSort {
	public SelectionSort() {
		// TODO Auto-generated constructor stub
	}
	private static void swap(int[] arr, int a, int b) {
		int temp = arr[a];
		arr[a] = arr[b];
		arr[b] = temp;
	}
	public static void SelectionSort(int[] arr) {
		int n = arr.length;
		if(n<=1) return;
		for(int i=0; i<n-1; i++) {
			int min = i;
			for(int j=i+1; j<n; j++) {
				if(arr[min]>arr[j]) {
					min = j;
				}
			}
			swap(arr,min,i);
		}
	}
}
