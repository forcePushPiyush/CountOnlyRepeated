// User function Template for Java

class Cor {
    // Pair Class
    static class Pair {
        long x;
        long y;

        Pair(long x, long y) {
            this.x = x;
            this.y = y;
        }
    }

    // Function to find repeated element and its frequency.
    public static Pair findRepeating(long arr[], int n) {
        long count = n-(arr[n-1]-arr[0]);
        if(count<=1)return new Pair(-1, -1);

        int low=0,high=n-1;
        long repeating =-1;
        while(low<=high){
            int mid=(low+high)/2;
            if(arr[mid]<arr[0]+mid){
                repeating =(long)arr[mid];
                high=mid-1;
            }
            else low=mid+1;
        }
        return new Pair(repeating, count);
    }
}