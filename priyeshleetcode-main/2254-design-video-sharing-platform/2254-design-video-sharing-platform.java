class VideoSharingPlatform {

    
    PriorityQueue<Integer> reused;
    Map<Integer, Video> hm;
    
    int lastIdUsed = -1;
    public VideoSharingPlatform() {
        
        reused = new PriorityQueue<>();
        hm = new HashMap<>();
    }
    
    public int upload(String video) {
        
        Video vid = new Video(video);
        int id;
        if(reused.size() > 0){            
            id = reused.poll();
        }
        else{
            id = lastIdUsed+1;
            lastIdUsed = id;
        }
        
        hm.put(id, vid); 
        return id;
    }
    
    public void remove(int videoId) {
        
        if(hm.containsKey(videoId)){
            hm.remove(videoId);
             reused.offer(videoId);
        }
       
    }
    
    public String watch(int videoId, int startMinute, int endMinute) {
        
        if(hm.containsKey(videoId)){
            hm.get(videoId).views = hm.get(videoId).views + 1;
            String content = hm.get(videoId).content;
            int end = Math.min(endMinute, content.length()-1);
            return content.substring(startMinute, end+1);            
        }
        
        return "-1";
        
    }
    
    public void like(int videoId) {
        
        if(hm.containsKey(videoId)){
            hm.get(videoId).likes = hm.get(videoId).likes + 1; 
        }
    }
    
    public void dislike(int videoId) {
        
        if(hm.containsKey(videoId)){
            hm.get(videoId).dislikes = hm.get(videoId).dislikes + 1; 
        }
    }
    
    public int[] getLikesAndDislikes(int videoId) {
        
        int[] result = new int[2];
        if(hm.containsKey(videoId)){
            result[0] = hm.get(videoId).likes;
            result[1] = hm.get(videoId).dislikes;
            return result;
        }
        
        return new int[]{-1};
    }
    
    public int getViews(int videoId) {
        
        if(hm.containsKey(videoId)){
           return  hm.get(videoId).views; 
        }
        
        return -1;
    }
}


class Video{
    
    int likes;
    int dislikes;
    int views;
    String content;
    
    Video(String content){
        likes = 0;
        dislikes = 0;
        views = 0;
        this.content = content;
    }
}