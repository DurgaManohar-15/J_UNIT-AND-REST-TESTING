package helloworld;

public class sumOfSquares {
	public int squares(int num) {
		int n= num;
		int ss=0;
		while(num>0) {
			int ans = n%10;
			ss=ss+(ans*ans);
			n=n/10;
		}
		return ss;
	}
}
