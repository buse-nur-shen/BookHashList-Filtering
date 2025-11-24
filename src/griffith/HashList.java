package griffith;

// Buse Nur Shen - 3135928

import java.util.*;

public class HashList<E> {
	
	// This is an array of LinkedLists. It holds the data.
    public LinkedList<E> data[];

    // This constructor makes the hash list with 'n' empty buckets
    @SuppressWarnings("unchecked")
    public HashList(int n) {
        data = (LinkedList<E>[]) (new LinkedList[n]);
        for (int j = 0; j < data.length; j++)
            data[j] = new LinkedList<E>();
    }

    // This method gets the index (bucket number) for the element
    private int hash(E x) {
        int k = x.hashCode();
        int h = Math.abs(k % data.length);
        return h;
    }

    // This method adds an element to the right bucket
    public void add(E x) {
        int index = hash(x);
        data[index].add(x);
    }

    // This method checks if an element is in the hash list
    public boolean contains(E x) {
        int index = hash(x);
        return data[index].contains(x);
    }

    // This method removes an element if it exists
    public boolean remove(E x) {
        int index = hash(x);
        return data[index].remove(x);
    }

    // This method shows all elements in the hash list
    public void displayLists() {
        for (int i = 0; i < data.length; i++) {
            if (data[i].size() > 0) {
                System.out.println("Bucket " + i + ":");
                for (E element : data[i]) {
                    System.out.println("  " + element);
                }
            }
        }
    }

    // This method shows what percent of buckets have elements
    public double percentUsed() {
        int count = 0;
        for (int j = 0; j < data.length; j++) {
            if (data[j].size() > 0)
                count++;
        }
        double p = count * 100.0 / data.length;
        return p;
    }

    // This method gives back all elements in a HashSet
    public HashSet<E> getAllEntries() {
        HashSet<E> allEntries = new HashSet<>();
        for (int i = 0; i < data.length; i++) {
            for (E element : data[i]) {
                allEntries.add(element);
            }
        }
        return allEntries;
    }
    
}