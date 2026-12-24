class LRUCache {

    public int capacity;
    LinkedHashMap<Integer,Integer> map;

    public LRUCache(int capacity) {

        map = new LinkedHashMap<>(capacity,0.75f,true);
        this.capacity=capacity;
 
    }
    
    public int get(int key) {

        if(map.containsKey(key))
        {
            return map.get(key);
        }
        
        return -1;
        
    }
    
    public void put(int key, int value) {

       map.put(key,value);
       int eldestKey=-1;

       if(map.size()>capacity)
       {
         for(Integer k : map.keySet())
         {
            eldestKey=k;
            break;
         }

         map.remove(eldestKey);

       }

        
    }
}
