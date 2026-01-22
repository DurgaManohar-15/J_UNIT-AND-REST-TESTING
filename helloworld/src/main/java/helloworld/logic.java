package helloworld;

public class logic {
	public int sumOfDigit(int num) {
		int n=num;
		int sum=0;
		while(num>0) {
			int ans =n%10;
			sum =sum+ans;
			n=n/10;
		}
		return sum;
	}
}
