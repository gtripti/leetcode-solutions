// Last updated: 12/30/2026, 5:08:05 PM
1class Solution {
2    public int findPoisonedDuration(int[] timeSeries, int duration) {
3        int total = 0;
4
5        for(int i =0; i< timeSeries.length -1; i++){
6            int diff = timeSeries[i+1] - timeSeries[i];
7
8            if(diff >= duration){
9                total = total + duration;
10            } else{
11                total = total + diff;
12            }
13        }
14
15        // for the last element
16        total = total +duration;
17
18
19        return total;
20        
21    }
22}