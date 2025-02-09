class Solution {
    public int minCost(int maxTime, int[][] edges, int[] passingFees) {
        ArrayList<ArrayList<road>> country= new ArrayList<ArrayList<road>>();
        int l=passingFees.length;
        for(int i=0;i<l;i++)
        {
            country.add(new ArrayList<road>());
        }
        for(int i=0;i<edges.length;i++)
        {
            country.get(edges[i][0]).add(new road(edges[i][1],edges[i][2]));
            country.get(edges[i][1]).add(new road(edges[i][0],edges[i][2]));
        }
        return smartdrive(maxTime,0,l-1,passingFees,country);
    }
    public int smartdrive(int maxTime, int s, int e, int []fees, ArrayList<ArrayList<road>> country)
    {
        PriorityQueue<costpriority> order= new PriorityQueue<costpriority>(new prioritycomparator());
        order.offer( new costpriority(fees[s],s,0));
        int []cost= new int[fees.length];
        int []time= new int[fees.length];
        Arrays.fill(cost,Integer.MAX_VALUE);
        Arrays.fill(time,Integer.MAX_VALUE);
        cost[s]=fees[s];
        time[s]=0;
        while(order.size()>0)
        {
            costpriority top=order.poll();
            int c=top.cost;
            int x=top.city;
            int t=top.time;
            if(t>maxTime)
                continue;
            if(x==e)
                return c;
            for(road i:country.get(x))
            {
                if(fees[i.city]+c<cost[i.city])
                {
                    cost[i.city]=fees[i.city]+c;
                    time[i.city]=i.time+t;
                    order.offer(new costpriority(cost[i.city],i.city,time[i.city]));
                }
                if(i.time+t<time[i.city])
                {
                    time[i.city]=i.time+t;
                    order.offer(new costpriority(fees[i.city]+c,i.city,time[i.city]));
                }
            }
        }
        return -1;
    }
    class road{
        int city;
        int time;
        road(int city,int time)
        {
            this.city=city;
            this.time=time;
        }
    }
    class prioritycomparator implements Comparator<costpriority>{
        public int compare(costpriority a, costpriority b)
        {
            return a.cost-b.cost;
        }
    }
    class costpriority{
        int cost;
        int city;
        int time;
        costpriority(int cost, int city, int time)
        {
            this.cost=cost;
            this.city=city;
            this.time=time;
        }
        
    }
}