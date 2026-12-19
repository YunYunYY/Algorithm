import java.io.*;
import java.util.*;
import java.math.*;


public class Main {
	public static void main(String[] args) throws IOException{
		BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
		int a = 0;
		String b = bf.readLine();
		for(int i=0;i<b.length();i++) a=(a*10+(b.charAt(i)-'0'))%20000303;
		System.out.println(a);
	}
	
}