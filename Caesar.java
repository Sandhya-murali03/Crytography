/******************************************************************************

                            Online Java Compiler.
                Code, Compile, Run and Debug java program online.
Write your code in this editor and press "Run" button to execute it.

*******************************************************************************/
import java.util.*;
public class Caesar
{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("PlainText: ");
		String pl=sc.nextLine();
		System.out.print("Key Value: ");
		int k=sc.nextInt();
		
		//gets the plaintext code
		System.out.print("PlainText Number: ");
		for(int i=0;i<pl.length();i++){
		    int c=(int) ((pl.charAt(i)-'a')%26);
		    System.out.print(c+" ");
		}
		
		//add the key value to change the position of the PlainText
		System.out.println();
		System.out.print("Cipher Text: ");
		for(int i=0;i<pl.length();i++){
		    int c=(int) ((pl.charAt(i)-'a' + k )%26); // keyvalue + plaintextpoistion changing
		    char d=(char) (c +'a'); // converts the number into alphabets
		    System.out.print(d+" ");
		    
		}
	}
}