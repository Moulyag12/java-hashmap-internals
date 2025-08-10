import java.util.ArrayList;
import java.util.LinkedList;

public class HashMapCode {
    static class HashMap<K,V>{
        private class Node{
            K key;
            V value;
            public Node(K key,V value){
                this.key=key;
                this.value=value;
            }
        }
        private int n;
        private int N;
        private LinkedList<Node> buckets[];

        public HashMap(){
            this.N=4;
            this.buckets=new LinkedList[4];
            for(int i=0;i<4;i++){
                this.buckets[i]=new LinkedList<>();
            }
        }

        public void put(K key,V value){
            int bi=hashFunction(key);
            int di=searchinLL(key,bi);
            if(di ==-1){
                buckets[bi].add(new Node(key,value));
                n++;
            }else{
                Node node=buckets[bi].get(di);
                node.value=value;
            }
            double lambda=(double)n/N;
            if(lambda>2.0){
                rehash();
            }
        }

        private void rehash() {
        LinkedList<Node>[]oldBuckets=buckets;
        buckets=new LinkedList[N*2];    
        
        for(int i=0;i<buckets.length;i++){
            buckets[i]=new LinkedList<>();
        }

        for(int i=0;i<oldBuckets.length;i++){
            LinkedList<Node>li=oldBuckets[i];
            for(int j=0;j<li.size();j++){
                Node node=li.get(j);
                put(node.key,node.value);
            }
           }
        }

        private int searchinLL(K key, int bi) {
            LinkedList<Node> li=buckets[bi]; 
             for(int i=0;i<li.size();i++){
                if(li.get(i).key==key){
                    return i;
                }
             }
             return -1;
        }
        
        private int hashFunction(K key) {
            int bi=key.hashCode();
            return Math.abs(bi)%N;
        }
        public V get(K key){
            int bi=hashFunction(key);
            int di=searchinLL(key,bi);
               if(di == -1){
                return null;
            }else{
                Node node=buckets[bi].get(di);
                return node.value;
            }
    }

    public boolean containsKey(K key){
        int bi=hashFunction((key));
        int di=searchinLL(key, bi);
        if(di==-1){
            return false;
        }else{
            return true;
        }
    }

    public V remove(K key){
        int bi=hashFunction(key);
        int di=searchinLL(key, bi);
        if(di==-1){
            return null;
        }
        else{
            Node node=buckets[bi].remove(di);
            return node.value;
        }
    }

    public boolean isEmpty(){
        return n==0;
    }

    public ArrayList<K> keySet(){
        ArrayList<K> keys=new ArrayList<>();
        for(int i=0;i<buckets.length;i++){
            LinkedList<Node> li=buckets[i];
            for(int j=0;j<li.size();j++){
                keys.add(li.get(j).key);
            }
        }
        return keys;
    }

}

public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("apple", 1);
        map.put("banana", 2);
        map.put("orange", 3);
        
        System.out.println(map.get("apple")); // Output: 1
        System.out.println(map.containsKey("banana")); // Output: true
        System.out.println(map.remove("orange")); // Output: 3
        System.out.println(map.isEmpty()); // Output: false
        
        ArrayList<String> keys = map.keySet();
        for (String key : keys) {
            System.out.println(key); // Output: apple, banana
        }
    }
}


//Time Complexity: O(lambda)
//worst case time complexity: O(N)