class Solution {
    public boolean isPalindrome(int x) {
        if (x<0){
            return false;

        }
        
        int rev = 0;
        
        int n = x;
        int dup = n;
        while(n!=0){
            
            int lastdigit = n%10;
            n = n/10;
            if(rev > Integer.MAX_VALUE/10 || rev < Integer.MIN_VALUE/10){
               
            }
            rev = (rev * 10) + lastdigit;
            

    }if(dup == rev){
                return true;
            }else{
                return false;
            }
}
}
        

