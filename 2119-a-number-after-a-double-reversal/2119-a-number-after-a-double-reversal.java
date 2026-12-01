class Solution {
    public boolean isSameAfterReversals(int num) {
    //     int rev=0;
    //     int real=num;
    //     while(num>0){
    //         int d=num%10;
    //         rev=rev*10+d;
    //         num=num/10;

    //     }
    //     int rev1=0;
    //       while(rev>0){
    //         int d=rev%10;
    //         rev1=rev1*10+d;
    //         rev=rev/10;
    //       }
    //       if(real==rev1){
    //         return true;
    //       }
    //       return false;
    // }
    return num==0 || num%10!=0;
}
}