package h1;

public class H1_main {
	public static void main(String[] args) {
		int[] x = {1,2,3,4,5}, y = {5,4,3,2,1};
		
		System.out.println(isMirrorArray(x,y));
	}
	
	public static boolean isMirrorArray(int[] a,int[] b) {
		if(a.length != b.length) {
			return false;
		}
			
		for (int i = 0 ; i < a.length ; i++) {
			if (a[i] != b[a.length - 1 - i]) {
				return false;					
			}
		}	
		return	true;
	}
}
