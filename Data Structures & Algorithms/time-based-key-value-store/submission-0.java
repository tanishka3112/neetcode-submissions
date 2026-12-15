
class TimeMap {
    private static class Entry {
        int timestamp;
        String value;

        Entry(int timestamp, String value) {
            this.timestamp = timestamp;
            this.value = value;
        }
    }

    private final Map<String, List<Entry>> map;

    public TimeMap() {
        map = new HashMap<>();
    }

    public void set(String key, String value, int timestamp) {
        map.computeIfAbsent(key, k -> new ArrayList<>())
           .add(new Entry(timestamp, value));
    }

    public String get(String key, int timestamp) {
        List<Entry> entries = map.get(key);
        if (entries == null || entries.isEmpty()) {
            return "";
        }

        // Binary search for the largest timestamp <= target timestamp (Floor)
        int low = 0;
        int high = entries.size() - 1;
        String result = "";

        while (low <= high) {
            int mid = low + (high - low) / 2;
            Entry current = entries.get(mid);

            if (current.timestamp <= timestamp) {
                result = current.value; // Valid candidate; try to find a larger timestamp <= target
                low = mid + 1;
            } else {
                high = mid - 1;         // Timestamp is too large; search left
            }
        }

        return result;
    }
}
