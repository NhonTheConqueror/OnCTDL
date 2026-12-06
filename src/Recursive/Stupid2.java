package Recursive;

public class Stupid2 {
	Stupid2(){}
	public static String ConvertToBin(int n) {
		if(n==0) return "0";
		if(n == 1) return "1";
		return ConvertToBin(n/2) + Integer.toString(n%2);
	}
	
	public static void main(String[] args) {
		Stupid2 stupid = new Stupid2();
		System.out.println(stupid.ConvertToBin(69));
	}
}
