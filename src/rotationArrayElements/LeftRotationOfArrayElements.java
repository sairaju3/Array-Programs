package rotationArrayElements;


public class LeftRotationOfArrayElements 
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
	
	public static void leftRotateElements(int [] a)
	{
		int temp = a[0];
		for(int i = 0 ;i<=a.length-2;i++)
		{
			a[i] = a[i+1];
		}
		a[a.length-1]=temp;
	}
	
	public static void main(String[] args)
	{
		int a [] = {1,2,3,4,5};
		
		System.out.println("Before Rotation");
		printElements(a);
		
		leftRotateElements(a);
		
		System.out.println("After Rotation (LEFT SIDE)");
		printElements(a);
		
	}

}
