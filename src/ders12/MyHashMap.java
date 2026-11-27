package ders12;

import java.util.ArrayList;
import java.util.Collection;

public class MyHashMap<K, V> {
  private int size;
  private int capacity;
  Node<K, V>[] buckets;

  public MyHashMap() {
    this.size = 0;
    this.capacity = 4;
    this.buckets = new Node[capacity];
  }

  public Collection<K> keySet(){
    Collection<K> collection = new ArrayList<>();
    for (int i = 0; i < capacity; i++) {
      Node<K, V> bucket = buckets[i];
      if (bucket != null) {
        while (bucket != null) {
          collection.add(bucket.key);
          bucket = bucket.next;
        }
      }
    }
    return collection;
  }

  public int getSize(){
    return size;
  }

  public V put(K key, V value) {
    int hashCode = key.hashCode();
    int index = hashCode % capacity;
    V returnedValue = null;

    Node<K, V> bucket = buckets[index];

    if (bucket == null) {
      buckets[index] = new Node<>(key, value, hashCode);
    } else {
      Node<K, V> current = bucket;
      while (true) {
        if (current.key.equals(key)) {
          current.value = value;
          returnedValue = null;
          break;
        }

        if (current.next == null) {
          current.next = new Node<>(key, value, hashCode);
          returnedValue = value;
          break;
        }

        current = current.next;
      }
    }
    size++;
    return returnedValue;
  }

  public V remove(K key) {
    int hashCode = key.hashCode();
    int index = hashCode % capacity;

    Node<K, V> current = buckets[index];
    Node<K, V> previous = null;

    while (current != null) {
      if (current.key.equals(key)) {
        if (previous == null) {
          buckets[index] = current.next;
        } else {
          previous.next = current.next;
        }

        size--;
        return current.value;
      }

      previous = current;
      current = current.next;
    }
    return null;
  }

  public V get(K key) {
    int hashCode = key.hashCode();
    int index = hashCode % capacity;
    V returnedValue = null;
    Node<K, V> bucket = buckets[index];

    while (bucket != null) {
      if (bucket.key.equals(key)) {
        returnedValue = bucket.value;
        break;
      }
      bucket = bucket.next;
    }
    return returnedValue;
  }

  public boolean isEmpty() {
    return size==0;
  }

  public void removeAll(){
    for (int i = capacity-1; i >= 0; i--) {
      buckets[i]=null;
    }
    size=0;
  }

  public boolean containsKey(K key) {
    int hashCode = key.hashCode();
    int index = hashCode % capacity;
    Node<K, V> bucket = buckets[index];
    boolean varMi = false;
    while (bucket!=null) {
      if (bucket.key.equals(key)) {
        varMi = true;
        break;
      }
      bucket = bucket.next;
    }
    return varMi;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("{");
    for (int i = capacity-1; i >= 0; i--) {
      Node<K, V> bucket = buckets[i];
      if (bucket != null) {
        while (bucket != null) {
          sb
              .append(bucket.key)
              .append("=")
              .append(bucket.value)
              .append(", ");
          bucket = bucket.next;
        }
      }
    }
    sb.append("}");
    return sb.toString();
  }
}
