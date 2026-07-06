/*
 * Program: Hash Table Implementation using Linked List with Separate Chaining
 * Description:
 * This program implements a Hash Table using an array of linked lists (separate
 * chaining). It stores the frequency of words in a paragraph, supports adding
 * and removing words from the hash table, and displays the contents of each
 * bucket after performing the operations.
 */
package datastructures;
class MyMapNode {

    String key;
    int value;
    MyMapNode next;

    public MyMapNode(String key, int value) {
        this.key = key;
        this.value = value;
        this.next = null;
    }
}

class MyHashTable {

    private static final int SIZE = 10;

    MyMapNode[] table = new MyMapNode[SIZE];

    private int getIndex(String key) {
        return Math.abs(key.hashCode()) % SIZE;
    }

    public void add(String key) {

        int index = getIndex(key);

        if (table[index] == null) {
            table[index] = new MyMapNode(key, 1);
            return;
        }

        MyMapNode curr = table[index];

        while (curr != null) {

            if (curr.key.equals(key)) {
                curr.value++;
                return;
            }

            if (curr.next == null)
                break;

            curr = curr.next;
        }

        curr.next = new MyMapNode(key, 1);
    }

    public void remove(String key) {

        int index = getIndex(key);

        MyMapNode curr = table[index];
        MyMapNode prev = null;

        while (curr != null) {

            if (curr.key.equals(key)) {

                if (prev == null) {
                    table[index] = curr.next;
                } else {
                    prev.next = curr.next;
                }

                return;
            }

            prev = curr;
            curr = curr.next;
        }
    }

    public void print() {

        for (int i = 0; i < SIZE; i++) {

            if (table[i] != null) {

                System.out.println("Bucket " + i);

                MyMapNode curr = table[i];

                while (curr != null) {
                    System.out.println(curr.key + " -> " + curr.value);
                    curr = curr.next;
                }

                System.out.println();
            }
        }
    }
}

public class HashTable {

    public static void main(String[] args) {

        String paragraph =
                "Paranoids are not paranoid because they are paranoid " +
                "but because they keep putting themselves deliberately " +
                "into paranoid avoidable situations";

        paragraph = paragraph.toLowerCase();

        String[] words = paragraph.split(" ");

        MyHashTable table = new MyHashTable();

        for (String word : words) {
            table.add(word);
        }

        System.out.println("Before Removing:\n");
        table.print();

        table.remove("avoidable");

        System.out.println("After Removing 'avoidable':\n");
        table.print();
    }
}