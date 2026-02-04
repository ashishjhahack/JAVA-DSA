package HashMap;

import java.sql.Struct;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;

public class HashMapImplementation {
    static class MyHashmap<K, V>{
        public static final int default_Capacity = 4;
        public static final float default_Load_factor = 0.75f;
        public class Node{
            K key;
            V value;
            Node(K key, V value){
                this.key = key;
                this.value = value;
            }
        }
        private int n;      // return the no. of entities in HashMap
        private LinkedList<Node>[] buckets;

        private void initBuckets(int N){// N - Capacity/size of Bucket Array

            // Make a array to insert the N LinkedList in bucket array
            buckets = new LinkedList[N];
            for (int i = 0; i < buckets.length; i++){
                buckets[i] = new LinkedList<>();   // in every index initialize the empty LL
            }
        }
        private int hashFunc(K key){
            int hc = key.hashCode();   // But after using hashCode their size not fix
            return (Math.abs(hc)) % buckets.length;   // That's why use this
        }

        // Traverse the LL and looks for a node with key, If found it return the index otherwise null
        private int searchInBucket(LinkedList<Node> LL, K key){
            for (int i = 0; i< LL.size(); i++){
                if (LL.get(i).key == key){
                    return i;
                }
            }
            return -1;
        }
        public MyHashmap(){
            initBuckets(default_Capacity);    // initialize the capacity of the bucket
        }
        private void reHash(){
            LinkedList<Node>[] oldBuckets = buckets;
            initBuckets(oldBuckets.length *2);
            n = 0;
            for (var bucket : oldBuckets){
                for (var node : bucket){
                    put(node.key, node.value);
                }
            }
        }
        public int size(){   // return the no. of entities in HashMap
            return n;
        }
        public void put(K key, V value){   // Insert/Update
            int bi = hashFunc(key);      // It generates the bucket index
            LinkedList<Node> currBucket = buckets[bi];
            int ei = searchInBucket(currBucket, key);    // ei --> Entry index
            if (ei == -1){   // means it is -1.So, key doesn't exist. So,we have to insert a new node
                Node node = new Node(key, value);
                currBucket.add(node);
                n++;
            }
            else{     // This is the update case
                Node currNode = currBucket.get(ei);
                currNode.value = value;   // change the current node value to the new value
            }

            if(n >= buckets.length * default_Capacity){    // means rehashing if n = Threshold_Value(3)
                reHash();
            }
        }
        public V get(K key){
            int bi = hashFunc(key);    // We always fund the bucket using HashFunc
            LinkedList<Node> currBucket = buckets[bi];
            int ei = searchInBucket(currBucket, key);
            if(ei != -1){     // Key exists
                Node currNode = currBucket.get(ei);
                return currNode.value;
            }
            else{        // Not exists
                return null;
            }
        }
        public V remove(K key){
            int bi = hashFunc(key);
            LinkedList<Node> currBucket = buckets[bi];
            int ei = searchInBucket(currBucket, key);
            if(ei != -1){     // key exists
                Node currNode = currBucket.get(ei);
                V val = currNode.value;
                currBucket.remove(ei);
                n--;
                return val;
            }
            return null;
        }
    }

    public static void main(String[] args) {
        MyHashmap<String, Integer> mp = new MyHashmap<>();
        System.out.println("Testing our put function");
        mp.put("a", 1);
        mp.put("b", 2);
        mp.put("c", 3);
        System.out.println("Testing size\n"+ mp.size());
        mp.put("c", 30);    // Update the value in c

        System.out.println(mp.get("a"));
        System.out.println(mp.get("c"));
        System.out.println(mp.get("d"));     // null

        System.out.println(mp.remove("b"));
        System.out.println("Testing size\n"+ mp.size());

        System.out.println("After rehashing code");
        mp.put("x", 61);
        mp.put("y", 323);
        System.out.println(mp.get("x"));
        System.out.println(mp.get("y"));
    }
}
