import java.util.*;

class MyHashMap {

    class Node {
        int key, value;
        Node next;

        Node(int k, int v) {
            key = k;
            value = v;
        }
    }

    private int size = 10;
    private Node[] bucket;

    public MyHashMap() {
        bucket = new Node[size];
    }

    private int hash(int key) {
        return key % size;
    }

    public void put(int key, int value) {
        int index = hash(key);
        Node head = bucket[index];

        Node curr = head;
        while (curr != null) {
            if (curr.key == key) {
                curr.value = value;
                return;
            }
            curr = curr.next;
        }

        Node newNode = new Node(key, value);
        newNode.next = head;
        bucket[index] = newNode;
    }

    public int get(int key) {
        int index = hash(key);
        Node curr = bucket[index];

        while (curr != null) {
            if (curr.key == key) {
                return curr.value;
            }
            curr = curr.next;
        }

        return -1;
    }

    public void remove(int key) {
        int index = hash(key);
        Node curr = bucket[index], prev = null;

        while (curr != null) {
            if (curr.key == key) {
                if (prev == null) {
                    bucket[index] = curr.next;
                } else {
                    prev.next = curr.next;
                }
                return;
            }
            prev = curr;
            curr = curr.next;
        }
    }

    public static void main(String[] args) {
        MyHashMap map = new MyHashMap();

        map.put(1, 10);
        map.put(2, 20);
        map.put(1, 30);

        System.out.println(map.get(1));
        map.remove(1);
        System.out.println(map.get(1));
    }
}