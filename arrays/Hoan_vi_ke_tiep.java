package pratice.arrays;

import java.util.Scanner;

public class Hoan_vi_ke_tiep {
	public static void main(String[] args) {
		// nhap vao n, mang arr tu 1 -> n, hay liet ke cac hoan vi cua arr
		
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		
		int[] arr = new int[n];
		init(arr, n);
		
		lietke(arr, n);
		
	}

	private static void lietke(int[] arr, int n) {
		// TODO Auto-generated method stub
		while(!checkFinal(arr, n)) {
			print(arr);
			genext(arr);
		}
		print(arr);
	}

	private static void genext(int[] arr) {
		// TODO Auto-generated method stub
		// tim vi tri dau tien nho hon vi tri ke tiep no
		int i = arr.length - 2;
		while(arr[i] > arr[i+1]) {
			i--;
		}
		
		int j = i;
		i = arr.length - 1;
		while(arr[j] > arr[i]) {
			i--;
		}
		
		swap(arr, i, j);
		
		int l = j + 1;
		int r = arr.length - 1;
		while(l < r) {
			swap(arr, l, r);
			l++;
			r--;
		}
	}

	private static void swap(int[] arr, int i, int j) {
		// TODO Auto-generated method stub
		int tamp = arr[i];
		arr[i] = arr[j];
		arr[j] = tamp;
	}

	private static void print(int[] arr) {
		// TODO Auto-generated method stub
		for(int x : arr) {
			System.out.print(x + " ");
		}
		System.out.println();
	}

	private static boolean checkFinal(int[] arr, int n) {
		// TODO Auto-generated method stub
		int i = n - 2;
		while(i >= 0 && arr[i] > arr[i + 1]) {
			i--;
		}
		
		if(i < 0)
			return true;
		
		return false;
	}

	private static void init(int[] arr, int n) {
		// TODO Auto-generated method stub
		for(int i = 0; i < n; i++) {
			arr[i] = i + 1;
		}
	}
	
	
}
