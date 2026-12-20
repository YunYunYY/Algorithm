import java.io.*;
import java.util.*;
import java.math.*;


public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
		int a = Integer.parseInt(bf.readLine());
		for(int i=0;i<a;i++){
		    StringTokenizer st = new StringTokenizer(bf.readLine());
		    long b = Long.parseLong(st.nextToken());
		    long c = Long.parseLong(st.nextToken());
		    System.out.println(b+c);
		}
	}

}