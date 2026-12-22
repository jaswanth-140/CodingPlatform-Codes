class Solution {
    public int minDeletion(String s, int k) {
        int[] freq=new int[26];
        int i;
        int n=s.length();
        for(i=0;i<n;i++)
        {
            char ch=s.charAt(i);
            freq[ch-'a']++;
        }
        Arrays.sort(freq);
        int sum=0;
        for(i=0;i<26-k;i++)
        {
            sum+=freq[i];
        }
        return sum;
    }
}