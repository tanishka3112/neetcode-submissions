class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int low = 1, high = Integer.MAX_VALUE;
        for(int pile : piles) high = Math.max(high,pile);
        while(low < high){
            int mid = low + (high - low)/2;
            if(isPossible(piles, mid, h)) high = mid;
            else low = mid + 1;
        }
        return low;
    }
    boolean isPossible(int[] piles, int mid, int h){
        long totalHours = 0;
        for(int pile : piles){
            totalHours += (pile + mid - 1)/mid;
            if(totalHours > h) return false;
        }
        return(totalHours <= h);
    }
}
