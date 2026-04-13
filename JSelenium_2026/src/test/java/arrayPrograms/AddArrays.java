package arrayPrograms;

public class AddArrays {

	public static void main(String[] args) {
		int[] arr = {10,20,5,15};
		int sum=10;
		for (int i = 0; i < arr.length; i++) {
			sum-=arr[i];
		}
		System.out.println("Sum value is: "+sum);

	}

}
