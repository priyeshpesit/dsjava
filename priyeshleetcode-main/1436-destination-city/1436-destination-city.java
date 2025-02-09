class Solution {
    public String destCity(List<List<String>> paths) 
    {
        HashMap<String,Integer> hmap = new HashMap<>();
        for(List<String> path:paths)
        {
            int i=0;
            for(String city:path)
            {
                if(i==0)
                    hmap.put(city,hmap.getOrDefault(city,0)-1);
                else
                    hmap.put(city,hmap.getOrDefault(city,0)+1);
                i++;
            }
        }
        for(String key:hmap.keySet())
        {
            if(hmap.get(key)==1)
                return key;
        }
        return "";
    }
}