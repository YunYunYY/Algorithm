import java.io.*;
import java.util.*;
import java.math.*;

public class Main {
	public static void main(String[] args) throws IOException{
		BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
		String s = bf.readLine();
		for(int i=0;i<s.length();i++){
		    if(s.charAt(i)>='A'&&s.charAt(i)<='Z') System.out.print((char)(s.charAt(i)-'A'+'a'));
		    else System.out.print((char)(s.charAt(i)-'a'+'A'));
		}
		
	}
	
}