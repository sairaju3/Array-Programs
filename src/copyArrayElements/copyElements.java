package copyArrayElements;

// COPYING CORRESPONDING INDEX VALUES
public class copyElements 
{
	public static void printElements(int[] arr)
	{
		System.out.print("[");
		for(int i =0;i<=arr.length-1;i++)
		{
			System.out.print(arr[i] +" ");
		}
		System.out.println("]");
	}
	public static int[] copyingElements(int[]arr,int[]newArray)
	{
		for(int i =0;i<=arr.length-1;i++)
		{
			newArray[i] = arr[i];
		}
		return newArray;
	}
	
	public static void main(String[] args) 
	{
		int arr[] = {1,2,3,4,5};
		int [] newArray = new int[arr.length];
		
		System.out.println("Before Copying.....");
		printElements(newArray);
		
		copyingElements(arr, newArray);
		
		System.out.println("After Copying.....");
		printElements(newArray);
	}

}
