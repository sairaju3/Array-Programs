package copyArrayElements;

// COPYING Elements - not CORRESPONDING INDEX VALUES
public class ReverseCopyElements 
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
	
	
	public static int[] copyElements(int[]arr,int[]newArray)
	{
		int index = 0;
		for(int i = arr.length-1;i>=0;i--)
		{
			newArray[index++] = arr[i];
//			index++;
		}
		return newArray;
	}
	
	public static void main(String[] args) 
	{
		int arr[] = {1,2,3,4,5};
		System.out.println("Array elements");
		printElements(arr);
		
		int [] newArray = new int[arr.length];
		
		System.out.println("Before Copying.....");
		printElements(newArray);
		
		copyElements(arr, newArray);
		
		System.out.println("After Copying.....");
		printElements(newArray);
	}
}
