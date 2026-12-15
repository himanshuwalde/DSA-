class Solution {
    public String shiftingLetters(String s, int[] shifts) {
        int n = s.length();
        char[] arr = s.toCharArray();
        int sum = 0;
        for(int i=n-1; i>=0; i--){
            sum = (sum + shifts[i]) % 26;
            arr[i] = shift(arr[i], sum);
        }
        return new String(arr);
    }
    public Character shift(Character ch, int val){
        return (char)('a' + (ch - 'a' + val) % 26);
    }
}
