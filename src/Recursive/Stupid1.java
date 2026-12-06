package Recursive;

public class Stupid1 {
	public Stupid1() {
		// TODO Auto-generated constructor stub
	}
	
	public static double S(int n) {
		if(n<0) return 0;
		return (2*n+1)*1.0/(2*n+2) + S(n-1);
	}
	
	public static void main(String[] args) {
		Stupid1 stupid = new Stupid1();
		System.out.println(stupid.S(1));
	}
}
