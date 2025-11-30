public class StringHelper {

    public int countCharacters(String str) {
        return str.length();
    }

    public String toUpperCase(String str) {
        return str.toUpperCase();
    }

    public String toLowerCase(String str) {
        return str.toLowerCase();
    }

    public boolean containsVowel(String str) {
        return str.contains("a") || str.contains("e") || str.contains("i") || str.contains("o") || str.contains("u");
    }

    public static void main(String[] args) {
        StringHelper strh = new StringHelper();
        System.out.println(strh.countCharacters("palindrome"));
        System.out.println(strh.toUpperCase("iloveyou"));
        System.out.println(strh.toLowerCase("P"));
        System.out.println(strh.containsVowel("Preet"));
    }

}
