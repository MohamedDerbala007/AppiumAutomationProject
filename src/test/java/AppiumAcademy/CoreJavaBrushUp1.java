package AppiumAcademy;

public class CoreJavaBrushUp1 {

	public static void main(String[] args) {
		int myNum = 5;
		String myName = "mohamed";
		char letter = 'a';
		double dec = 5.99;
		boolean myCard = true;

		System.out.println("my name is " + myName);

		int[] arr = new int[4];

		arr[0] = 1;
		arr[1] = 2;
		arr[2] = 3;
		arr[3] = 5;

		int[] arr2 = {1, 4, 6, 9, 12};

		System.out.println(arr[3]);
		System.out.println(arr2[3]);

		for (int i = 0; i < arr2.length; i++) {
			System.out.println(arr2[i]);
		}

		String[] name = {"mohamed", "ahmed", "mostafa"};

		for (int i = 0; i < name.length; i++) {
			System.out.println(name[i]);
		}

		for (String s : name) {
			System.out.println(s);
		}

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] % 2 == 0) {
				System.out.println(i);
			}
		}
	}
}
