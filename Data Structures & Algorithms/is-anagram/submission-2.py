class Solution:
    def isAnagram(self, s: str, t: str) -> bool:
        new_dict = {}
        other_dict = {}
        if len(s) != len(t):
                return False
        for i in range(len(s)):
                if s[i] in new_dict:
                    new_dict[s[i]] = new_dict[s[i]] + 1
                else:
                    new_dict[s[i]] = 1
        for i in range(len(t)):
                if t[i] in other_dict:
                    other_dict[t[i]] = other_dict[t[i]] + 1
                else:
                    other_dict[t[i]] = 1
        if new_dict == other_dict:
            return True
        else:
            return False