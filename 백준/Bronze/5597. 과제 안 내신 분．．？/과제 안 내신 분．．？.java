import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException{
		BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
		boolean[] aa = new boolean[30];
		for(int i=0;i<28;i++) aa[Integer.parseInt(bf.readLine())-1]=true;
		for(int i=0;i<30;i++) if(!aa[i]) System.out.println(i+1);
	}
	
}