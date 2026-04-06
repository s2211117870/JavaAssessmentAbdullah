
public class StringNumberUtils {

	public static void main(String[] args) {

		isPalindrome("Ekitike");
		isPalindrome("ekitike");
		isPalindrome("e kitike");
		
		System.out.println("hello has " + countVowels("hello")+ " vowels" );

		int[] a1 = {1, 2, 3, 4, 5, 6};
	    System.out.println(sumEvenNumbers(a1));

	}
	
	public static boolean isPalindrome(String input) {
		int left = 0;
		int right= input.length()-1;
		boolean check = true;
		while(left<right) {
			if(input.charAt(right)==' ')
				right--;
			if(input.charAt(left)==' ')
				left++;
			if (Character.toLowerCase(input.charAt(right))!=Character.toLowerCase(input.charAt(left))) {
				check = false;
				break; 
			}
			left++;
			right--;
		}
		if (check == true)
			System.out.println(input + " is palindrome");
		else
			System.out.println(input + " is not palindrome");
		return check;
	}
	
	public static int countVowels(String input) {
		int count = 0;
		if(input != null) {
		for(int i =0;i<input.length();i++) {
			if(Character.toLowerCase(input.charAt(i))=='a'||Character.toLowerCase(input.charAt(i))=='e'||Character.toLowerCase(input.charAt(i))=='i'||Character.toLowerCase(input.charAt(i))=='o'||Character.toLowerCase(input.charAt(i))=='u')
				count++;
		}
		}
		return count;
	}
	public static int sumEvenNumbers(int[] numbers) {
		if (numbers == null || numbers.length == 0) {
	        return 0;
	    }
	    int sum = 0;
	    for (int i=0;i<numbers.length;i++) {
	        if (numbers[i] % 2 == 0) {
	            sum += numbers[i];
	        }
	    }
	    return sum;
	}

}
