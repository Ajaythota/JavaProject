public class Palindrome {

    public static void main(String [] args){

        String str= args[0];

        str=str.toLowerCase();
        int left=0;
        int right=str.length()-1;
         boolean isPalindrome=true;
        while(left < right) {

            if(str.charAt(left) !=str.charAt(right)){
                isPalindrome = false;
                left=right;
                break;
            }
            left++;
            right--;


        }
   System.out.println(isPalindrome);  // O(n)complexity


    }
}
