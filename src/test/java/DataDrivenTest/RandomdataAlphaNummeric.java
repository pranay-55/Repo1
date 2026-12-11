package DataDrivenTest;

public class RandomdataAlphaNummeric {
	public static void main(String[] args) {
         int n = 20;
        
        // Pool of characters to choose from
        String AlphaNumericString = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789abcdefghijklmnopqrstuvwxyz";
        
        // Initialize StringBuilder with an initial capacity of n
        StringBuilder sb = new StringBuilder(n);
        
        for (int i = 0; i < n; i++) {
            // Generate a random index between 0 and AlphaNumericString length - 1
            int index = (int) (AlphaNumericString.length() * Math.random());
            
            // Append the character at the generated index to sb
            sb.append(AlphaNumericString.charAt(index));
        }
        
        // Print the final random alphanumeric string
        System.out.println(sb.toString());
	}

}
