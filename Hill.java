
import java.util.*;
public class Hill
{
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    System.out.print("PlainText: ");
	    String pl=sc.nextLine();
	    System.out.print("Keyword Matrix: ");
	    int n=sc.nextInt();
	    int arr[][]=new int[n][n];
	    
	    //getting the keyword matrix values
	    for(int i=0;i<n;i++){
	        for(int j=0;j<n;j++){
	            arr[i][j]=sc.nextInt();
	        }
	    }
	    System.out.println("KEY WORD MATRIX: ");
	    //printing those values of the keyword matrix
	    for(int i=0;i<n;i++){
	        for(int j=0;j<n;j++){
	            System.out.print(arr[i][j]+" ");
	        }
	        System.out.println();
	    }
	    System.out.println();
	    //getting the values of plaintext alphabets to Number
	    int c=0;
	    System.out.println("Plain Text: ");
	    for(int i=0;i<pl.length();i++){
	        c=(int)((pl.charAt(i)-'a')%26);
	        System.out.print(c+" ");
	    }
	    
	    System.out.println();
	    System.out.println("Plain Text Numbered matrix: ");
	    //length()plaintext == row*column
	    int len=pl.length()/2;
	    int in=0;
	    int pl_mat[][]=new int[len][len]; //assign 2*2 matrix(word)
	    //converting it inot matrix
	    for(int i=0;i<len;i++){
	        for(int j=0;j<len;j++){
	            pl_mat[i][j]=(pl.charAt(in++)-'a');
	            System.out.print(pl_mat[i][j]+" ");
	        }
	        System.out.println();
	    }
	    //(keymatrx * plaintext matrix)mod 26 --> encrypted MATRIX
		System.out.println("ENCRYPTED MATRIX: ");
		int res[][]=new int[n][n];
		
	    for(int i=0;i<n;i++){
			for(int j=0;j<n;j++){
				
				res[i][j]+=((pl_mat[i][j]*arr[i][j])%26);//numbered matrix
				//System.out.print(res[i][j]+" ");
				for(int a=0;a<1;a++){
					for(int b=0;b<1;b++){
						char mat[][]=new char[n][n];
						mat[i][j]=(char)(res[i][j] + 'a');
						System.out.print(mat[i][j]);
					}
				}
			}
			
		}
		
		
	}
}