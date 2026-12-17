class Solution {
    public String multiply(String num1, String num2) {
        // If either number is zero, the result is zero
        if (num1.equals("0") || num2.equals("0")) {
            return "0";
        }

        int m = num1.length();
        int n = num2.length();
        int[] pos = new int[m + n];

        // Multiply each digit from right to left
        for (int i = m - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 0; j--) {
                int mul = (num1.charAt(i) - '0') * (num2.charAt(j) - '0'); 
                
                // Indices in the array where this multiplication result goes
                int p1 = i + j;
                int p2 = i + j + 1;
                
                // Add the current multiplication result to whatever is already at p2
                int sum = mul + pos[p2];

                // Update the array with the new carry and digit
                pos[p1] += sum / 10;
                pos[p2] = sum % 10;
            }
        }

        // Build the final string
        StringBuilder sb = new StringBuilder();
        for (int p : pos) {
            // Skip leading zeros
            if (!(sb.length() == 0 && p == 0)) {
                sb.append(p);
            }
        }
        
        return sb.toString();
    }
}