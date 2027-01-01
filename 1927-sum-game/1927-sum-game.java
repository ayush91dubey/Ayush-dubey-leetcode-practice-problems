class Solution {
    public boolean sumGame(String num) {

        int n = num.length();
        int sum1 = 0;
        int sum2 = 0;
        int q1 = 0;
        int q2 = 0;

        for (int i = 0; i < n; i++) {

            if (i < n / 2) {

                if (num.charAt(i) == '?') {
                    q1++;
                } else {
                    sum1 = sum1 + (num.charAt(i) - '0');
                }

            } else {

                if (num.charAt(i) == '?') {
                    q2++;
                } else {
                    sum2 = sum2 + (num.charAt(i) - '0');
                }
            }
        }

        if ((q1 + q2) % 2 != 0) {
            return true;
        } else {

            int difference = sum1 - sum2;
            int required = 9 * (q2 - q1);

            if (2 * difference == required) {
                return false;
            } else {
                return true;
            }
        }
    }
}