class FileSharing {
    // userID chunckIDs
    Map<Integer, Set<Integer>> userMap;
    PriorityQueue<Integer> reuseId;
    int ID = 1;
    
    public FileSharing(int m) {
        reuseId = new PriorityQueue<>();
        userMap = new HashMap<>();
    }
    
    public int join(List<Integer> ownedChunks) {
        int currID = assignId();
        userMap.put(currID, new HashSet<>(ownedChunks));
        
        return currID;
    }
    
    public void leave(int userID) {
        // put this userID into minHeap
        reuseId.offer(userID);
        userMap.remove(userID);
    }
    
    public List<Integer> request(int userID, int chunkID) {
        List<Integer> result = new ArrayList<>();
        for(int user : userMap.keySet()) {
            if(userMap.get(user).contains(chunkID)) {
                result.add(user);
            }
        }
        // this step is important
        // if result is not empty that means there is at least one user contains this chunk
        // Therefore, after the user request the chunk, the user had it.
        if(!result.isEmpty()) {
            userMap.get(userID).add(chunkID);
        }
        
        return result;
    }
    
    private int assignId() {
        if(reuseId.isEmpty()) {
           return ID++; 
        }
        else {
            return reuseId.poll();
        }
    }
}

/**
 * Your FileSharing object will be instantiated and called as such:
 * FileSharing obj = new FileSharing(m);
 * int param_1 = obj.join(ownedChunks);
 * obj.leave(userID);
 * List<Integer> param_3 = obj.request(userID,chunkID);
 */