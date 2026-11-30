class Solution {
    public boolean checkInclusion(String s1, String s2) {

        if(s2.length() < s1.length()){return false;}

        int[] keyMap = new int[26];

        for(int i=0;i<s1.length();i++){
            keyMap[s1.charAt(i) - 'a']++;
        }
        int windowSize = s1.length();

        int[] charMap = new int[26];

        for(int i=0;i<windowSize;i++){
            charMap[s2.charAt(i) - 'a']++;
        }

        if(Arrays.equals(keyMap,charMap)){return true;}
        int r=windowSize;
        for(int l=1;l <= s2.length()-windowSize;l++){
            charMap[s2.charAt(l-1) - 'a']--;
            charMap[s2.charAt(r) - 'a']++;


            if(Arrays.equals(keyMap,charMap)){return true;}
            r++;
        }

        return false;
    }
}
