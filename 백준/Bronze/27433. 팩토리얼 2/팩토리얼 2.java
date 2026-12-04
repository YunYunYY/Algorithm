import java.io.*;
import java.util.*;
import java.math.*;

public class Main {
	public static void main(String[] args) throws IOException{
		BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
		long a = Long.parseLong(bf.readLine());
		long b = 1;
		for(long i=1;i<=a;i++) b*=i;
		System.out.println(b);
		
		
	}
	
}