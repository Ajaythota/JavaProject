import java.util.Locale;

public class Anagram {



    public static void main (String [] args){
        boolean isAnagram=true;
        if (args.length==2) {
            String S = args[0].toLowerCase();
            String T = args[1].toLowerCase();
            if (S.length() != T.length()) {
                isAnagram = false;
                System.out.println(" Not an Anagram");

                return;
            }
             int []  count= new int[26];
            for (char c :S.toCharArray()){
                 count[c - 'a']++;
            }
            for(char c :T.toCharArray()){
                count[c -'a']--;
                if (count[c-'a'] < 0) {
                    isAnagram = false;
                    System.out.println("Not an Anagram");
                    return;
                }
            }



        }else{
            System.out.println("expecting  two agruments" );
            return;
        }

       System.out.println(" This is an Anagram");

    }
}
