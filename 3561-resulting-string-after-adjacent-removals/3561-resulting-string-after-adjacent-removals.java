class Solution {
    public String resultingString(String s) {
        int n = s.length();
        Stack<Character> st = new Stack<>();
        for (char c : s.toCharArray()) {
            int k = c - 'a' + 1;
            if (!st.isEmpty() && (Math.abs(c - st.peek()) == 1 || Math.abs(c - st.peek()) == 25)) {
                st.pop();
            } else {
                st.push(c);
            }
        }
        StringBuilder sb = new StringBuilder();
        for (char c : st) {
            sb.append(c);
        }
        return sb.toString();
    }
}