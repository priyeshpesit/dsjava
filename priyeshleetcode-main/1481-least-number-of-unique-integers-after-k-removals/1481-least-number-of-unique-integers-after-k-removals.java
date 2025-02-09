class Solution {
    public int findLeastNumOfUniqueInts(int[] arr, int k) {
        
        Map<Integer,Integer>counter=new HashMap<>();
        
        for(int i=0;i<arr.length;i++){
            int ct=counter.getOrDefault(arr[i],0);
            counter.put(arr[i],ct+1);
        }
        
        Queue<Pair>pq=new PriorityQueue<>(new Comparator<Pair>(){
            public int compare(Pair a,Pair b){
                //System.out.print(a.getValue()+" "+b.getValue());
                //return(a.getValue()-b.getValue()); 
                int p=(int)a.getValue();
                int q=(int)b.getValue();
                return(p-q);
                //return(1);
            }
        });
        
        Set<Integer>key=counter.keySet();
        
        for(int data:key){
            Pair<Integer,Integer>p1=new Pair(data,counter.get(data));
            pq.offer(p1);
        }
        
        while(!pq.isEmpty() && k>0){
            Pair<Integer,Integer>p1=pq.poll();
            
            int val=p1.getValue()-1;
            
            if(val!=0)
                pq.offer(new Pair(p1.getKey(),val));
            k-=1;
            
        }
        int ans=0;
        while(!pq.isEmpty()){
            pq.poll();
            ans+=1;
        }
        return(ans);
    }
}