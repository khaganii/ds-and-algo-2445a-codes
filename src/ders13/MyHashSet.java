package ders13;

import ders12.MyHashMap;

public class MyHashSet<K> {
  private MyHashMap<K, Object> myHashMap;

  public MyHashSet(){
    this.myHashMap = new MyHashMap<>();
  }

  public boolean add(K key) {
    return myHashMap.put(key, new Object()) != null;
  }

  public boolean remove(K key) {
    return myHashMap.remove(key) != null;
  }

  public int getSize() {
    return myHashMap.getSize();
  }

  public boolean isEmpty(){
    return myHashMap.isEmpty();
  }

  @Override
  public String toString() {
    return myHashMap.keySet().toString();
  }

  public boolean contains(K key) {
    return myHashMap.containsKey(key);
  }

  public void removeAll(){
    myHashMap.removeAll();
  }
}
