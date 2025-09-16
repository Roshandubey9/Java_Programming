package String;


import java.util.Arrays;
import java.util.HashSet;

public class String_operations {

    /*
    String matching expressions
    Keep letters & digits [^a-zA-Z0-9]
    Remove only digits [0-9]
    Keep only a–z [^a-z]
    Keep only A-z [^A-z]
    Keep letters & digits [^a-zA-Z0-9\\s]

    \s → matches whitespace (space, tab, newline)
    \d → matches digits [0-9]
    \w → matches letters, digits, underscore [a-zA-Z0-9_]
    \W → matches anything not [a-zA-Z0-9_]
    \\s\\W → matches one or more white space and punctuation
   */
    public static void main(String[] args) {
        ReverseString("Padma");
        Palindrome("davad");
        CountVowelandConstants("automation");
        test("apmosys");
        AnagramString("listen", "silent");
        removeDuplicateChars("Programming");
        CountOccurenceOfeachChar();
        ReverseWithoutch("I am working at apmosys");
        CapitalizeFirstChar();
        StringLength("roshan");
        findTotalDigitAndChar("roshan1234");
    }
    // #1 Reverse a String
    public static void ReverseString(String Test) {
        String reveresedString="";
        for(int i=Test.length()-1;i>=0; i--) {
            reveresedString+=Test.charAt(i);
        }
        System.out.println(reveresedString);
    }

    // #2 Plalindrome String
    public static void Palindrome(String Test) {
        String reveresedString="";
        for(int i=Test.length()-1;i>=0; i--) {
            reveresedString+=Test.charAt(i);
        }
        if(reveresedString.equals(Test)) {
            System.out.println("The String is palindrome");
        }else {
            System.out.println("The String is not palidrome. "+Test);
        }
    }

    // #3 Check how many vowels and consonants present in word
    public static void CountVowelandConstants(String Test) {
        int vowels = 0;
    int consonants = 0;

    for (int i = 0; i < Test.length(); i++) {
        char ch = Character.toLowerCase(Test.charAt(i)); // convert to lowercase

        if (Character.isLetter(ch)) { // count only letters
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                vowels++;
            } else {
                consonants++;
            }
        }
    }

    System.out.println("Vowels: " + vowels + " Consonants: " + consonants);
    }

    // #4 Check how many time same word is present in a sentence.
    public static void test(String Test) {
        int count=0;
        String Sentence="Hi im working at apmosys. Apmosys is a good platform to build your carreer. Apmosys is a startup company. good company is apmosys.";
        //removes white spaces and
        String[] words=Sentence.split("[\\s+\\W]+");
        for(String part : words) {
            if(Test.equalsIgnoreCase(part.toLowerCase())) {
                count++;
            }
        }
        System.out.println("words present for "+count+" times in the sentence.");
    }

    // #5 Verify a string is Anagram
    public static void AnagramString(String Test, String Test2) {
        if(Test.length()==Test2.length()) {
            char[] letters=Test.toCharArray();
            char[] letters2=Test2.toCharArray();
            Arrays.sort(letters);
            Arrays.sort(letters2);

            if(Arrays.equals(letters, letters2)) {
                System.out.println("#4 tring is Anagram");
            } else {
                System.out.println("Not Anagram");
            }
        }


    }

    // #5 Remove duplicate characters from a string
    public static void removeDuplicateChars(String test) {
        StringBuilder sb = new StringBuilder();
        HashSet<Character> seen = new HashSet<>();
        
        for(int i=0;i<test.length();i++){
            char ch = test.charAt(i);
            
            if(!seen.contains(ch)){
                sb.append(ch);
                seen.add(ch);
            }
        }
        
        System.out.println(sb);

    }

    // #6 Count occurrences of each character in a String
    public static void CountOccurenceOfeachChar() {
         String Test = "programming";
        StringBuilder sb = new StringBuilder();
        
        // Outer loop using index
        for (int i = 0; i < Test.length(); i++) {
            char c = Test.charAt(i);

            // Check if this character was already processed
            if (sb.indexOf(String.valueOf(c)) == -1) {
                int count = 0;

                // Inner loop using index
                for (int j = 0; j < Test.length(); j++) {
                    char d = Test.charAt(j);
                    if (c == d) {
                        count++;
                    }
                }

                // Mark character as processed
                sb.append(c);

                // Print result
                System.out.println(c + " - " + count);
            }
        }

    }

     // #6.1 Count occurrences of each character in a String
    public static void CountOccurenceOfeachChar1() {
    String Test = "programming";
    StringBuilder sb = new StringBuilder();

    // Outer loop using index
    for (int i = 0; i < Test.length(); i++) {
        char c = Test.charAt(i);

        // Check if this character was already processed (using contains)
        if (!sb.toString().contains(String.valueOf(c))) {
            int count = 0;

            // Inner loop using index
            for (int j = 0; j < Test.length(); j++) {
                char d = Test.charAt(j);
                if (c == d) {
                    count++;
                }
            }

            // Mark character as processed
            sb.append(c);

            // Print result
            System.out.println(c + " - " + count);
        }
    }
}

    // #7 Reverse a String without reversing the charactes
    public static void ReverseWithoutch(String Test) {
               
        String[] word =Test.split("\\s+");
        
        for(int i=word.length-1; i>=0;i--){
            System.out.print(word[i] + " ");
        }
    }

    // #8 Reverse a String without reversing the charactes
    public static void CapitalizeFirstChar() {
        String ttt="iam working in apmosys";
        String[] words=ttt.split("\\s+");
        StringBuilder sb=new StringBuilder();
        for(String w:words) {
            sb.append(Character.toUpperCase(w.charAt(0))).append(w.substring(1)).append(" ");
        }
        System.out.println("#8 "+sb);
    }

    //#9 String length without using length() method
    public static int StringLength(String str) {
        int count = 0;
        while (true) {
            try {
                str.charAt(count);
                count++;
            } catch (Exception e) {
                break;
            }
        }
        return count;
    }

    //#10 find the total digit and total character in string
    public static void findTotalDigitAndChar(String Test) {
        int countChar=0;
        int countDigit=0;
        StringBuilder digit = new StringBuilder();
        StringBuilder word = new StringBuilder();
        
        
        for(int i=0;i<=Test.length()-1;i++){
            char ch=Test.charAt(i);
            
            if(Character.isDigit(ch)){
              digit.append(ch);
                countDigit++;
            }else if(Character.isLetter(ch)){
                 word.append(ch);
                countChar++;
                
            }
        }
        System.out.println("Number of Character is: " + countChar + " Character is: " + word);
        System.out.println("Number of Digit is: " + countDigit + " Digit is: "+ digit);
    } 
    
    //#11 Word Count in the given sentence
    public static void WordCount(String Test) {
        String[] words=Test.split("\\s+");
        System.out.println("Total words present in the sentence: "+words.length);
    }  
}