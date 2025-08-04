public class Main {
    public static class MyHashMap <K,V> {

        MyEntry [] hashTable;

        MyHashMap()
        {
            hashTable = new MyEntry[16];
        }

        MyHashMap(int capacity)
        {
            //can take it to nearest power of 2 to minimize collision
            hashTable = new MyEntry[capacity];
        }

        void put(K key, V value) {
            int index = Math.abs(key.hashCode()) % hashTable.length;
            System.out.println(index);
            MyEntry<K, V> entry = hashTable[index];

            if (entry == null) {
                hashTable[index] = new MyEntry<>(key, value);
                return;
            }

            MyEntry<K, V> prevEntry = null;
            while (entry != null) {
                if (entry.getKey().equals(key)) {
                    entry.setValue(value);
                    return;
                }
                prevEntry = entry;
                entry = entry.next;
            }

            prevEntry.setNext(new MyEntry<>(key, value));
        }

        public V get(K key) {

            int hashCode = key.hashCode() % hashTable.length;
            System.out.println(hashCode);
            MyEntry node = hashTable[hashCode];

            while(node != null) {
                if(node.key.equals(key)) {
                    return (V)node.value;
                }
                node = node.next;
            }
            return null;
        }


    }
    public static class MyEntry <K,V> {
        K key;
        V value;
        MyEntry<K,V> next;

        MyEntry(K key, V value)
        {
            this.key = key;
            this.value = value;
            this.next = null;
        }

        public K getKey() {
            return key;
        }

        public void setKey(K key) {
            this.key = key;
        }

        public V getValue() {
            return value;
        }

        public void setValue(V value) {
            this.value = value;
        }

        public MyEntry<K, V> getNext() {
            return next;
        }

        public void setNext(MyEntry<K, V> next) {
            this.next = next;
        }
    }


    public static void main(String[] args) {

        MyHashMap<Integer, String> map = new MyHashMap<>(7);
        map.put(1, "hi");
        map.put(2, "my");
        map.put(3, "name");
        map.put(4, "is");
        map.put(5, "Shrayansh");
        map.put(6, "how");
        map.put(7, "are");
        map.put(8, "you");
        map.put(9, "friends");
        map.put(10, "?");

        String value = map.get(5);
        System.out.println(value);

        System.out.println(SingletonClass.getInstance().hashCode());


    }


}