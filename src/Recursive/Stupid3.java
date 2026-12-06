package Recursive;

public class Stupid3 {
	public Stupid3() {
		// TODO Auto-generated constructor stub
	}
	
	public static boolean Divide39(int n) {
		int ans = Divide(n);
		System.out.println(ans);
		return ans%3==0 && ans%9!=0;
	}
	public static int Divide(int n) {
		if(n==0) return 0;
		return Divide(n/10) + n%10;
	}
	
	public static void main(String[] args) {
		Stupid3 st = new Stupid3();
		System.err.println(st.Divide39(15));
	}
}
