

import java.util.*;
public class polyalphabetic
{
	public static void main(String[] args) {
	    
	   Scanner sc=new Scanner(System.in);
	   System.out.print("PlainText: ");
	   String pl=sc.nextLine();
	   System.out.print("Keyword: ");
		String key=sc.nextLine();
		
		
		
		//gets the number of the PlainText
		System.out.println("Plaintext Number: ");
		for(int i=0;i<pl.length();i++){
		    int c=(int)((pl.charAt(i)-'a')%26);
		    System.out.print(c+" ");
		}
		System.out.println();
		System.out.println("Cipher Number: ");
		//gets the number of the Keyword
		for(int i=0;i<key.length();i++){
		    int c=(int)((key.charAt(i)-'a')%26);
		    System.out.print(c+" ");
		}
		
		
		//do the opertaion of polyalphabetic ((p+k)mod 26))
		System.out.println();
		System.out.println("Cipher Text: ");
		if(key.length() == pl.length()){
		for(int i=0;i<pl.length();i++){
		    int c=(int)((pl.charAt(i)-'a')%26);
		    int d=(int)((key.charAt(i)-'a')%26);
		    int res=(c+d)%26;
		    for(int j=0;j<1;j++){ //for one time execution fo the loop
		        char cip=(char)(res+'a');  //converts the ((p+k)mod 26)) into alphabets
		        System.out.print(cip+" ");
		    }
		}
		}
	}
}