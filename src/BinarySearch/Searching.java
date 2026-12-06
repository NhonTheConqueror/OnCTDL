package BinarySearch;

public class Searching {
	Searching(){}
	public static boolean binSearch(int[] arr, int num) {
		int n = arr.length;
		
		if(n<=1) {
			return n==1 && arr[0]==num;
		}
		//f-First ; l-Last ; m-mid
		int f=0, l=n-1, m;
		while(f<=l) {
			m = (f+l)/2;
			if(arr[m]==num) return true;
			else if(arr[m]<num) {
				f = m+1;
			}
			else { //arr[m]>num
				l = m-1;
			}
		}
		return false;
	}
	
	public static void main(String[] args) {
		int[] arr = {1,3};
		Searching s = new Searching();
		System.out.println(s.binSearch(arr, 1));
	}
	
}

