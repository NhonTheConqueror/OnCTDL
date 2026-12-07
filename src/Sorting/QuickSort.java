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
	
	//sorting
	private static void quickSort(int[] arr, int left, int right) {
		int n = arr.length;
		if (left >= right) return;
		//pivot muôn là số nào, nằm ở đâu cũng được : ưu tiên trung vị
		int pivot = arr[n/2];
		int i = left, l=left, r = right;
		
		while(i<r) {
			if(arr[i]<pivot) {
				swap(arr,i,l);
				i++;l++;
			}
			else if(arr[i]>pivot) {
				swap(arr,i,r);
				r--;
			}
			else i++;
		}
		
		quickSort(arr, l, i-1);
		quickSort(arr, i+1, r);
	}
	
}
