package merge_array;

public class MergeTwoArrays
{
	public static void printElements(int[] arr) 
	{
		System.out.print("[");
		for (int i = 0; i <= arr.length - 1; i++)
		{
			if(i==arr.length-1)
				System.out.print(arr[i]);
			else
				System.out.print(arr[i] + ",");
		}
		System.out.println("]");
	}
	
	public static int[] merge(int []a,int[] b)
	{
		int [] c = new int[a.length + b.length];
		
		for(int i=0;i<=a.length-1;i++)
		{
			c[i] = a[i];
		}
		
		int index = a.length;
		for(int i =0;i<=b.length-1;i++)
		{
			c[index++] = b[i];
		}
		return c;
	}
	
	public static void main(String[] args) 
	{
		int [] a = {1,2,3,4,5};
		int [] b = {6,7,8};
		
		System.out.println("First Array...");
		printElements(a);
		System.out.println("Second Array...");
		printElements(b);
		
//		printElements(merge(a, b));
		
		int[] mergedArray = merge(a,b);
		
		System.out.println("After Merging Two Arrays");
		printElements(mergedArray);

	}

}
