class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int n =gas.length;
        int sumgas=0;
        int sumcost=0;
        for(int i=0;i<n;i++)
        {
            sumgas+=gas[i];
            sumcost+=cost[i]; 
        }
        if(sumgas<sumcost){return -1;}
        int currgas=0;
        int startind=0;
        for(int i =0;i< n;i++)
        {
            currgas+=gas[i]-cost[i];
            if(currgas<0)
            {
                startind=i+1;
                currgas=0;
            }
        }
        return startind;
    }
}
