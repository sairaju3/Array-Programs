package adv2;

import java.util.Arrays;

public class CheckPalindrome
{
	public static int[] reverseArray(int [] arr)
	{
		int [] rev = new int [arr.length];
		int index = 0;
		for(int i= arr.length-1;i>=0;i--)
		{
			rev[index++] = arr[i];
		}
//		System.out.println(Arrays.toString(rev));
		return rev;
	}
	public static boolean checkPlaindrome(int [] arr)
	{
		int [] rev = reverseArray(arr);
		for(int i =0;i<=arr.length-1;i++)
		{
			if(rev[i]!=arr[i])
				return false;
		}
		return true;
	}
	public static void main(String[] args) {
		int [] arr = {1,2,3,2,1};
		
		if(checkPlaindrome(arr))
			System.out.println("Palindrome");
		else
			System.out.println("Not Palindrome");
	}

}
