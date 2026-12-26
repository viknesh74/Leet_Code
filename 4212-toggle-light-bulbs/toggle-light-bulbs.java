class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int [] b= new int[101];
        for (int c:bulbs) b[c]++;
        List<Integer> a= new ArrayList<>();
        for(int i=1;i<=100;i++)
        if(b[i]%2==1) a.add(i);
        return a;        
    }
}