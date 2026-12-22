class Solution {
    public boolean isAnagram(String s, String t) {
        char[] charsS = s.toCharArray();
        char[] charsT = t.toCharArray();
        HashMap<Character, Integer> sHash = new HashMap<>(s.length());
        HashMap<Character, Integer> tHash = new HashMap<>(t.length());
        if (s.length() != t.length()) {
            return false;
        }
        if (s.length() == 0 && t.length() == 0) {
            return true;
        }
        //compare sets here here
        for (int i = 0; i < charsS.length; i++) {
            sHash.put(charsS[i], sHash.getOrDefault(charsS[i], 0) + 1);
            tHash.put(charsT[i], tHash.getOrDefault(charsT[i], 0) + 1);
        }
        return sHash.equals(tHash);
    }
}
