import java.util.Hashtable;

public class HashTableBroCode {
    /* HashTable = A data structure that stores unique keys to values ex.<Integer, String>
    Each key/value pair is known as an Entry
    FAst insertion, look up deletion of key/value pairs
    Not ideal for small data sets, great with large data sets

    hashing = takes a key and computes an integer (formula will vary based on key & data type)
    in hash table, we use the hash % capacity to calculate an index number

    key.hashCode() % capacity = index

    bucket = an indexed storage location for one or more Entries
    can store multiple Entries in case of a collision (linked similarly a linkedList)

    collision  = hash function generates the same index for more than one key
    less collisions = more efficiency

    Runtime complexity: Best case 0(1)
    Worst cae O(n)
     */
    public static void integerHashCode() {
        Hashtable<Integer,String> table = new Hashtable<>(10);
        table.put(55, "Sunil");
        table.put(46, "Shashank");
        table.put(70, "Mukesh");
        table.put(25, "Uddahp");
        //table.remove(55);
        for (Integer key: table.keySet()) {
            System.out.println(key.hashCode() % 11 + " " + key + " " + table.get(key));
        }
    }
    public static void stringHashCode() {
        Hashtable<String,String> table = new Hashtable<>();
        table.put("53", "Sunil");
        table.put("22", "Shashank");
        table.put("74", "Mukesh");
        table.put("38", "Uddahp");
        for (String key: table.keySet()) {
            System.out.println(key.hashCode() % 11 + " " + key + " " + table.get(key));
        }
    }
    public static void main(String[] args) {
        stringHashCode();
        System.out.println();
        integerHashCode();
    }
}
