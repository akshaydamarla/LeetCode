class RandomizedSet {
    List<Integer> set ;
    public RandomizedSet() {
        set = new ArrayList<>();
    }
    
    public boolean insert(int val) {
        if(set.contains(val)){
            return false;
        }
        set.add(val);
        return true;
    }
    
    public boolean remove(int val) {
        if(!set.contains(val)){
            return false;
        }
        set.remove(set.indexOf(val));
        return true;
        
    }
    
    public int getRandom() {
        Random random = new Random();
        int randomIndex = random.nextInt(set.size());
        return set.get(randomIndex);
    }
}

/**
 * Your RandomizedSet object will be instantiated and called as such:
 * RandomizedSet obj = new RandomizedSet();
 * boolean param_1 = obj.insert(val);
 * boolean param_2 = obj.remove(val);
 * int param_3 = obj.getRandom();
 */