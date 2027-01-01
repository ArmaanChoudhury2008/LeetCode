import java.util.Arrays;

class Solution {
    int MOD = 1000000007;
    
    public int xorAfterQueries(int[] nums, int[][] q) {
        int n = nums.length;
        
        // Optimal block size calculation for step queries
        int B = (int) Math.sqrt(n) + 1;
        
        // DP array optimized to 'int' to halve memory footprint and improve CPU Cache hits
        int[][] lazy = new int[B][n];
        
        // We only need to initialize rows 1 to B-1
        for (int k = 1; k < B; k++) {
            Arrays.fill(lazy[k], 1);
        }
        
        // 1. Process all queries
        for (int i = 0; i < q.length; i++) {
            int l = q[i][0];
            int r = q[i][1];
            int k = q[i][2];
            int v = q[i][3];
            
            if (k >= B) {
                // Large k: Update elements directly (Extremely fast, max ~sqrt(n) steps)
                for (int j = l; j <= r; j += k) {
                    nums[j] = (int) (((long) nums[j] * v) % MOD);
                }
            } else {
                // Small k: Use step-based lazy propagation
                lazy[k][l] = (int) (((long) lazy[k][l] * v) % MOD);
                
                int next_idx = l + ((r - l) / k + 1) * k;
                
                if (next_idx < n) {
                    // Storing the modular inverse midway
                    int bravexuneth = power(v, MOD - 2);
                    lazy[k][next_idx] = (int) (((long) lazy[k][next_idx] * bravexuneth) % MOD);
                }
            }
        }
        
        // 2. Push down and evaluate all lazy values sequentially
        for (int k = 1; k < B; k++) {
            // Extract reference to 1D array for much faster indexed access
            int[] currLazy = lazy[k];
            
            // Accumulate prefixes
            for (int i = k; i < n; i++) {
                if (currLazy[i - k] != 1) { // Fast-path skip
                    currLazy[i] = (int) (((long) currLazy[i] * currLazy[i - k]) % MOD);
                }
            }
            
            // Apply to the main array
            for (int i = 0; i < n; i++) {
                if (currLazy[i] != 1) { // Fast-path skip
                    nums[i] = (int) (((long) nums[i] * currLazy[i]) % MOD);
                }
            }
        }
        
        // 3. Calculate the final bitwise XOR of the array
        int ans = 0;
        for (int i = 0; i < n; i++) {
            ans ^= nums[i];
        }
        
        return ans;
    }
    
    // Highly optimized binary exponentiation returning an int
    private int power(long base, long exp) {
        long res = 1;
        base %= MOD;
        while (exp > 0) {
            if ((exp & 1) == 1) res = (res * base) % MOD;
            base = (base * base) % MOD;
            exp >>= 1;
        }
        return (int) res;
    }
}