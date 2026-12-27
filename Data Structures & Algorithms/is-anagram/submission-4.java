class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        char[] sArray = s.toCharArray();
        char[] tArray = t.toCharArray();

        HashMap<Character, Integer> hashS = new HashMap<>(s.length());
        HashMap<Character, Integer> hashT = new HashMap<>(t.length());

        for (int i = 0; i < s.length(); i++) {
            hashS.put(sArray[i], hashS.getOrDefault(sArray[i], 0) + 1);
            hashT.put(tArray[i], hashT.getOrDefault(tArray[i], 0) + 1);
        }
        return hashS.equals(hashT);
    }
}
