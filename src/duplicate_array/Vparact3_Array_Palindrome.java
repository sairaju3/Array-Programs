package duplicate_array;

import java.util.Arrays;

public class Vparact3_Array_Palindrome 
{
	public static int[] reverseCopy(int [] arr)
	{
		int [] rev = new int[arr.length];
		int index=0;
		
		for(int i=arr.length-1;i>=0;i--)
		{
			rev[index++] = arr[i];
		}
		return rev;
	}
	
	public static boolean checkPalindrome(int [] arr)
	{
		int [] rev = reverseCopy(arr);
		int count =0;
		boolean con = true;
		
		for(int i=0;i<=arr.length-1;i++)
		{
			if(arr[i]!=rev[i])
				return false;
		}
		return true;
	}
	public static void main(String[] args) {
		
		int [] arr = {1,2,3,2,1};
		System.out.println(Arrays.toString(arr));

		if(checkPalindrome(arr))
			System.out.println("Palindrome....");
		else
			System.out.println("Not Palindrome....");
	}

}
