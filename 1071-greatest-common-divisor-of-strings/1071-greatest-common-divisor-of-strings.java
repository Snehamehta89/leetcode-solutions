class Solution {

    public int gcd(int a,int b)
    {
        int gcd=1;
        for(int i=1 ; i<=((a>b)?b:a) ; i++)
        {
            if(a%i==0 && b%i==0)
                gcd = i;
        }
        return gcd;
    }

    public String gcdOfStrings(String str1, String str2) {
        String ans = "";

        if(!(str1 + str2).equals(str2 + str1))
            return ans;
        
        return str1.substring(0,gcd(str1.length(),str2.length()));
    }
}