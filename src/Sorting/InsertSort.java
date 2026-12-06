package Sorting;

public class InsertSort {
	public InsertSort() {
		// TODO Auto-generated constructor stub
	}
	private static void swap(int[] arr, int a, int b) {
		int temp = arr[a];
		arr[a] = arr[b];
		arr[b] = temp;
	}
	
	public static void Insert(int[] arr) {
		int n= arr.length;
		if(n<=1) return;
		
		for(int i=1;i<n;i++) {
			int ins = i;
			while(ins>0 && arr[ins-1]>arr[ins]) {
				swap(arr,ins-1,ins);
				ins--;
			}
		}
	}
	
}
