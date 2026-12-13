class Solution {
    // public int lengthOfLongestSubstring(String s){
    //     int length = 0;
    //     for(int i = 0;i<s.length();i++){
    //         StringBuilder substring = new StringBuilder();
    //         for(int j = i;j<s.length();j++){
    //                if(substring.toString().contains(String.valueOf(s.charAt(j)))){
    //                    break;
    //                }
    //                substring.append(s.charAt(j));
    //         }
    //         length = Math.max(length,substring.length());
    //     }
        
    //     return length;
    // }
public static int lengthOfLongestSubstring(String s) {

    HashSet<Character> hashSet = new HashSet<>();

    int length = 0;
    int i = 0;

    for (int r = 0; r < s.length(); r++) {

        char character = s.charAt(r);

        while (hashSet.contains(character)) {
            hashSet.remove(s.charAt(i));
            i++;
        }

        hashSet.add(character);

        length = Math.max(length, r - i + 1);
    }

    return length;
}

}


