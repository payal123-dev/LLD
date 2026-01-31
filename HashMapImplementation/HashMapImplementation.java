package HashMapImplementation;

import java.util.Map;

public class HashMapImplementation<K,V> {

    private static final int  INITIAL_SIZE = 1<<4;
    private static final int MAXIMUM_CAPACITY = 1 << 30;

    Entry[] hashTable;

    HashMapImplementation()
    {
        hashTable=new Entry[INITIAL_SIZE];
    }

    HashMapImplementation(int capacity)
    {
        int tableSize = tableSizeFor(capacity);
        hashTable= new Entry[tableSize];
    }

    private int tableSizeFor(int capacity) {
        int n=capacity-1;
        n |= n >>> 1;
        n |= n >>> 2;
        n |= n >>> 4;
        n |= n >>> 8;
        n |= n >>> 16;
        return (n < 0) ? 1 : (n >= MAXIMUM_CAPACITY) ? MAXIMUM_CAPACITY : n+1;
    }

    class Entry<K,V>
    {
        K key;
        V value;
        Entry next;
        Entry(K k,V v)
        {
            this.key=k;
            this.value=v;
        }

        public K getKey() {
            return key;
        }

        public V getValue() {
            return value;
        }

        public void setKey(K key) {
            this.key = key;
        }

        public void setValue(V value) {
            this.value = value;
        }
    }

    public void put(K key,V value)
    {
        int hashCode=key.hashCode()%hashTable.length;
        Entry node=hashTable[hashCode];

        if(node==null)
        {
            hashTable[hashCode]=new Entry(key,value);
        }
        else {

            Entry previousNode=node;
            while(node!=null)
            {
                if(key.equals(node.getKey()))
                {
                    node.setValue(value);
                    return;
                }
                previousNode=node;
                node=node.next;
            }
            previousNode.next=new Entry(key,value);
        }
    }

    public V get(K key)
    {
        int hashCode=key.hashCode()%hashTable.length;
        Entry node=hashTable[hashCode];
        while(node!=null)
        {
            if(node.getKey().equals(key))
                return (V) node.getValue();
            node=node.next;

        }

        return null;
    }

    public static void main(String args[]) {

        HashMapImplementation<Integer, String> map = new HashMapImplementation<Integer, String>(7);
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

        String value = map.get(8);
        System.out.println(value);


    }

}
