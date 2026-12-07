class Solution {
    public char nextGreatestLetter(char[] letters, char target) {
        int [] freq= new int[26];
        Arrays.fill(freq,0);
        for(char x:letters){
            freq[x-'a']++;
        }
        int z=target-'a';
        for(int i=z+1;i<26;i++){
            if(freq[i]>0){
                
                return (char) ('a'+i);
            }
        }
        return letters[0];

    }
}