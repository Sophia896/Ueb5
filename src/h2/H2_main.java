package h2;

public class H2_main {

	public static void main(String[] args) {
		int n= 4567, digits= 0;
		int [] a = {0,0,0,0,0,0,0,0,0};
		
		if (
				n ==0 ) {
			digits= 1;
	} else {
			for (int b = n; b > 0; b = b/ 10)
		{ digits++; }
	}
		
		System.out.println(digits);

		for (int i = a.length -1; n > 0; i--)
		{ a [i] = n % 10;
		n= n/ 10;
		}
		for (int i= 0; i< a.length ;i++)
		{ System.out.print(a[i] + " ");


}
	}
}
