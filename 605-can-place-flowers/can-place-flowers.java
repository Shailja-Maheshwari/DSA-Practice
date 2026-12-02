class Solution {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        int count=0;
        if(flowerbed.length==1)
        {
            if(n==0 || flowerbed[0]==0)
            {
                return true;
            }
            return false;
        }
        if(flowerbed[0]==0 && flowerbed[1]==0)
        {
            flowerbed[0]=1;
            count=1;
        } 
        
        for(int i=2;i<flowerbed.length-1;i++ )
        {
            int prev=flowerbed[i-1];
            int next=flowerbed[i+1];
            if(flowerbed[i]==0 && prev==0 && next==0)
            {
                flowerbed[i]=1;
                count++;
            }
        }
         if(flowerbed[flowerbed.length-1]==0 && flowerbed[flowerbed.length-2]==0)
        {
            flowerbed[flowerbed.length-1]=1;
            count++;
        } 
        return count>=n;
    }
}