class Solution {
    public boolean isPalindrome(String s) {
        // Convert to lowercase and remove all non-alphanumeric characters
    String cleanedString = s.toLowerCase().replaceAll("[^a-z0-9]", "");

    // Reverse the cleaned string
    String reversed = new StringBuilder(cleanedString).reverse().toString();

    // Compare reversed with cleaned string
    return cleanedString.equals(reversed);
    }
}
