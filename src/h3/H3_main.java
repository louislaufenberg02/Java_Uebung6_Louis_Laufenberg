package h3;

public class H3_main {
	public static void main(String[] args) {
		int[] x = {1,2,3,4,5}, y = {5,4,3,2,1};
		
		System.out.println(compareArraysVal(x,y));
	}
	
	public static boolean compareArraysVal(int[] a,int[] b) {
		if(a.length != b.length) {
			return false;
		}
		for (int i = 0 ; i < a.length ; i++) {
			int val = a[i];
			int countA = 0;
			int countB = 0;
					
			for (int j = 0 ; j < a.length ; j++ ) {
				if (a[j] == val) {
					countA++;
				}
			}
			
			for (int j = 0 ; j < b.length ; j++ ) {
				if (b[j] == val) {
					countB++;
				}
			}
			
			if (countA != countB) {
				return false;
			}
		}
		return true;
	}
}
