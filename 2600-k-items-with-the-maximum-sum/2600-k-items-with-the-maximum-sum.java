class Solution {
    public int kItemsWithMaximumSum(int numOnes, int numZeros, int numNegOnes, int k) {
        if(numOnes>=k){
            return k;
        }
        else if(numOnes+numZeros>=k){
            return numOnes;
        }
        int count=k-(numOnes+numZeros);
        return numOnes-count;
    }
}