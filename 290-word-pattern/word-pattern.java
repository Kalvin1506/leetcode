class Solution {
    public boolean wordPattern(String pattern, String s) {
        String[] str = s.trim().split("\\s+");
        
        // 1. Lengths must match
        if (pattern.length() != str.length) {
            return false;
        }
        
        HashMap<Character, String> charToWord = new HashMap<>();
        HashSet<String> usedWords = new HashSet<>();
        
        // 2. Loop up to pattern.length()
        for (int i = 0; i < pattern.length(); i++) {
            char ch = pattern.charAt(i);
            String word = str[i];
            
            if (charToWord.containsKey(ch)) {
                // Check if existing mapping matches current word
                if (!charToWord.get(ch).equals(word)) {
                    return false;
                }
            } else {
                // 3. Ensure this word isn't already mapped to another character
                if (usedWords.contains(word)) {
                    return false;
                }
                charToWord.put(ch, word);
                usedWords.add(word);
            }
        }
        
        return true;
    }
}
