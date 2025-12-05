package h2;

import java.util.Arrays;

public class H2_Main {

	public static void main(String[] args) {
		
		int[] a = {2, 7, 1, 9};
		int[] b = {5, 6, 7};
		
		int[] c = change(a ,b ,3 ,2);
		
		System.out.print("c = " + Arrays.toString(c));
	}
		
	public static int[] change(int[] a, int[] b, int start, int end) {
			
		if (end <= start) {
				
			return new int[0];
		}
			
		if (Arrays.compare(a, b) != 0) {
				
			return Arrays.copyOfRange(a, 0, a.length);
		}
			
		else {
			Arrays.sort(a);
			return Arrays.copyOfRange(a, start, end);
		}
	}
}
