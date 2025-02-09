class Solution:
    def countPaths(self, n: int, roads: List[List[int]]) -> int:
        
        #graph
        graph = collections.defaultdict(list)
        
        for u,v,t in roads:
            graph[u].append((v,t))
            graph[v].append((u,t))
        
        #apply dijkstra
        d_time = collections.defaultdict(lambda: float("inf"))
        count = collections.defaultdict(int)
        
        count[0] = 1
        q = [(0,0)] #time, src
        heapq.heapify(q)    
        
        while q:
            t, node = heapq.heappop(q)
            
            for nei, nei_t in graph[node]:
                
                if t+nei_t < d_time[nei]:
                    d_time[nei] = t+nei_t
                    count[nei] = count[node]
                    
                    #update into the heap
                    heapq.heappush(q, (d_time[nei], nei))
                    
                elif t+nei_t == d_time[nei]:
                    count[nei] += count[node]
                    
                    #update to the heap
                    #heapq.heappush(q, (d_time[nei], nei))
                else: continue
            
        
        return count[n-1]%(10**9+7)
        