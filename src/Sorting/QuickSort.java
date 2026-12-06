package Sorting;

public class QuickSort {
	public QuickSort() {
		// TODO Auto-generated constructor stub
	}
	private static void swap(int[] arr, int a,int b) {
		int temp = arr[a];
		arr[a] = arr[b];
		arr[b] = temp;
		return;
	}
	
	public static void quickSort(int[] arr) {
		int n = arr.length;
		if(n<=1) return;
		quickSort(arr, 0, n-1);
	}
	
	private static void quickSort(int[] arr, int left, int right) {
		int n = arr.length;
		//pivot muôn là số nào, nằm ở đâu cũng được : ưu tiên trung vị
		int p = (n%2==0) ? n/2-1 : n/2;
		int pivot = arr[ p ];
		int i = left, l=left, r = right;
		
		while(l<r) {
			if(arr[l]>pivot) {
				
			}
		}
	}
	
}
