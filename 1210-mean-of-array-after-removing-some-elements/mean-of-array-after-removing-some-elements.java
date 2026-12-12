class Solution {
    public double trimMean(int[] arr) {
        Arrays.sort(arr);
        double mean =0;
        int remove = arr.length/20;
        double sum =0;
        int count =0;
        for(int i=remove ;i<arr.length-remove;i++){
            sum +=arr[i]; 
            count++;
        }
        mean = sum/count;
        return mean;
    }
}