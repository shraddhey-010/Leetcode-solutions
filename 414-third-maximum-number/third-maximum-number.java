class Solution {
    public int thirdMax(int[] nums) {

     long first_largest=Long.MIN_VALUE;
     long   second_largest=Long.MIN_VALUE;
    long third_largest=Long.MIN_VALUE;
     
     for(long i:nums)
     {
       if(i>first_largest)
       { long c=first_largest;
         long d=second_largest;
        first_largest=i;
        second_largest=c;
        third_largest=d;
       }
       else if(i<first_largest && i>second_largest)
       {
         long d=second_largest;
        second_largest=i;
        third_largest=d;
       }
       else if(i<second_largest && i>third_largest)
       {
        third_largest=i;
       }

     }
     if(third_largest==Long.MIN_VALUE)
     {
        return (int)first_largest;
     }
     else
     return (int)third_largest;
        
    }
}