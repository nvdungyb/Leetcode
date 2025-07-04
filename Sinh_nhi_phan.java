package pratice;

import java.util.Scanner;

public class Sinh_nhi_phan {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		
		//
		generate(n);
	}

	private static void generate(int n) {
		// TODO Auto-generated method stub
		int[] a = new int[n];
		do{
			print(a);
			gen(a);
		}while(!check(a));
		print(a);
	}

	private static void gen(int[] a) {
		// TODO Auto-generated method stub
		int i = a.length - 1;
		while(a[i] == 1) {
			a[i] = 0;
			i--;
		}
		
		a[i] = 1;
	}

	private static boolean check(int[] a) {
		// TODO Auto-generated method stub
		for(int x : a) {
			if(x == 0)
				return false;
		}
		
		return true;
	}

	private static void print(int[] a) {
		// TODO Auto-generated method stub
		for(int x : a) {
			System.out.print(x + " ");
		}
		System.out.println();
	}
}
