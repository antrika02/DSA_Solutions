class Solution {
    public String resultingString(String s) {
        StringBuilder st = new StringBuilder();

        for (char c : s.toCharArray()) {
            int n = st.length();

            if (n > 0) {
                char p = st.charAt(n - 1);

                if (Math.abs(p - c) == 1 || Math.abs(p - c) == 25) {
                    st.deleteCharAt(n - 1);
                    continue;
                }
            }

            st.append(c);
        }

        return st.toString();
    }
}