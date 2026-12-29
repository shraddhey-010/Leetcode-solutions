class Solution {
    public int countCompleteDayPairs(int[] hours) {
        int[] arr= new int[24];int count=0;
        for(int i=0;i<hours.length;i++)
        {
            int rem =hours[i]%24;
            int need_to_form_pair=(24-rem)%24;
            count=count+arr[need_to_form_pair];
            arr[rem]++;
        }

        return count;

        
    }
}