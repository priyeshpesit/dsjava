class Solution {
    public List<List<Long>> splitPainting(int[][] segments) {
        
        Map<Long,Long> map = new TreeMap<>();      //Map that store all data points with accumulated sum for that point.
        for(int[] segment:segments){           
            map.put(Long.valueOf(segment[0]),map.getOrDefault(Long.valueOf(segment[0]),0L)+Long.valueOf(segment[2]));//start of segment increments
            map.put(Long.valueOf(segment[1]),map.getOrDefault(Long.valueOf(segment[1]),0L)-Long.valueOf(segment[2]));//end of segment decrements
        }        
        List<List<Long>> result= new ArrayList();       
        Map.Entry<Long,Long> prev=null;
        long sum=0;//Cumulative sum       
        for(Map.Entry<Long,Long> current:map.entrySet()){          
            if(prev!=null){         
                List<Long> temp=Arrays.asList(prev.getKey(),current.getKey(),sum);                  
                if(sum!=0)
                result.add(temp);           
            }
             prev=current;
             sum=sum+current.getValue();
            
        }       
        return result;
        
    }
}