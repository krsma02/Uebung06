package p3;

public class P3_main {

	public static int methode(int[] a) {
		int max = -1;
		int k = a.length;
		for (int i = 0; i < k; i++) {
			for (int j = i+1; j < k; j++) {
				if (a[j] > a[i]) {
					max = a[j];
				}
				if (max < 0 && Math.abs(max) == a[i]) {
					max = a[i];
				}
			}
		}
		return max;
	}

	public static void main(String[] args) {
		int[] arr1 = { 1, 3, 2, 5, 4 };
		int[] arr2 = { 10, 7, 8, 6 };
		int[] arr3 = { 5, 5, 5, 5 };
		int[] arr4 = { 9 };
		int[] arr5 = { -2, -5, -1, -3 };
		int[] arr6 = {1,-4,-5,5,-2};
		int[] arr7 = {1,-4,-5,4,-2};
		System.out.println(methode(arr1));
		System.out.println(methode(arr2));
		System.out.println(methode(arr3));
		System.out.println(methode(arr4));
		System.out.println(methode(arr5));
		System.out.println(methode(arr6));
		System.out.println(methode(arr7));
	}

}
