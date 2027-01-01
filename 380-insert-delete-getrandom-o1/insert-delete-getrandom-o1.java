import java.util.*;

class RandomizedSet {
    private final List<Integer> list;
    private final Map<Integer, Integer> map;
    private final Random rand;

    public RandomizedSet() {
        list = new ArrayList<>();
        map = new HashMap<>();
        rand = new Random();
    }

    public boolean insert(int val) {
        if (map.containsKey(val)) {
            return false;
        }
        map.put(val, list.size());
        list.add(val);
        return true;
    }

    public boolean remove(int val) {
        Integer idx = map.get(val);
        if (idx == null) {
            return false;
        }

        int lastIdx = list.size() - 1;
        int lastVal = list.get(lastIdx);

        // Move last element into the removed slot
        list.set(idx, lastVal);
        map.put(lastVal, idx);

        // Remove last slot
        list.remove(lastIdx);
        map.remove(val);
        return true;
    }

    public int getRandom() {
        return list.get(rand.nextInt(list.size()));
    }
}