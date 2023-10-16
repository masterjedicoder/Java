package Basics;

public class FindeDuplicate {
    public static void main(String[] args) {
        String sentence = "How many duplicates are there?";
        System.out.println(sentence);
    
        String charectars = "";
        String dups = "";
        
        for(int i = 0; i < sentence.length(); i++) {
            String currentchar = Character.toString(sentence.charAt(i));
            if (charectars.contains(currentchar)) {
                if (!dups.contains(currentchar)){
                    dups += currentchar + ",";
                }
            }
            charectars += currentchar;
        }
        System.out.println(dups);

    }
}