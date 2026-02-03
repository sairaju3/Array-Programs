package duplicate_array;

import java.util.Arrays;

/*31. WAP TO REMOVE ONLY EVEN DUPLICATES ELEMENTS PRESENT IN THE GIVEN ARRAY.

	Test Case 1:
		i/p: {2,3,5,1,2,4,6,1,5,4}
		o/p: {2,3,5,1,4,6,1,5}

	Test Case 2:
		i/p: {2,3,3,4,1,6}
		o/p: No Even Duplicate Elements
*/

public class Vpractise
{
	public static int countEvenDuplicates(int arr[])
	{
		int count = 0;
		int visited = Integer.MIN_VALUE;
		for(int i=0;i<=arr.length-1;i++)
		{
			if(arr[i]!=visited && arr[i]%2==0)
			{
				for(int j=i+1;j<=arr.length-1;j++)
				{
					if(arr[j]%2==0 )
					{
						if(arr[i]==arr[j])
						{
							count++;
							arr[j]=visited;
						}
					}
				}
			}
		}
		System.out.println(visited);
		return count;
		
	}
	
	public static int[] copyNonEvenDuplicates(int [] arr,int size)
	{
		int [] nw = new int[arr.length-size];
		int visited = Integer.MIN_VALUE;
		int index =0;
		for(int i=0;i<=arr.length-1;i++)
		{
			if(arr[i]!=visited)
			{
				nw[index++] = arr[i];				
			}
		}
		return nw;
	}
	
	public static void main(String[] args) {
		int arr[] = {2,3,5,1,2,4,6,1,5,4};
		System.out.println("Given Array : "+Arrays.toString(arr));
		
		int evenCount = countEvenDuplicates(arr);
		System.out.println("Given Array : "+Arrays.toString(arr));
		if(evenCount>0)
		{
			int [] nonDuplicate = copyNonEvenDuplicates(arr, evenCount);
			System.out.println("Non even duplicate: "+Arrays.toString(nonDuplicate));
		}
		else
			System.out.println("No even elements in the goven array");
	}
}
