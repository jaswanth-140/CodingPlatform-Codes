class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> s=new HashSet<>();
        for(int ele:bulbs)
        {
            if(s.contains(ele))
            {
                s.remove(ele);
            }
            else
            {
                s.add(ele);
            }
        }

        List<Integer> l=new ArrayList<>(s);
        Collections.sort(l);
        return l;
    }
}