/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n)
    {
        int mid=0; 
        int end =n;
        int start =1;
        while(end>=start){
            
            mid=start+(end-start)/2;
            if(end==start){
                break;
            }
            boolean y=isBadVersion(mid);
            if (y== true){
                end=mid;
            }
            else{
                start=mid+1;
            }
        }
        return mid;
    }
}