import java.io.*;
import java.util.*;
import java.math.*;


public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
		int a = Integer.parseInt(bf.readLine());
		for(int i=0;i<a;i++){
		    String s = bf.readLine();
		    if(s.length()>=6 && s.length()<=9) System.out.println("yes");
		    else System.out.println("no");
		}
	}

}