/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        long l = 1,h = n;
        while(l <= h){
            long mid = (l + h)/2;
            if(isBadVersion((int)mid)){
                h = mid - 1;
            }
            else{
                l = mid + 1;
            }
        }
        return (int)l;
    }
}