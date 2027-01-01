/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int low=0;
        int hight=n;
        while(low<hight){
            int mid=low+(hight-low)/2;
            if( isBadVersion(mid)){


                hight=mid;

            }else{
                low=mid+1;
            }
        }
        return low;
    }
}