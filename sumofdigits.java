package forloop;

public class sumofdigits {
	public static void main (String[]args) {
		int num=124;
		int sum=0;
		for(;num>0;) {
			sum=sum+num%10;
			num=num/10;
			
		}
		System.out.println(sum);
	}

}
