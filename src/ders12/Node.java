package ders12;

public class Node<K, V> {
  int hash;
  K key;
  V value;
  Node<K, V> next;

  public Node (K key, V value, int hash){
    this.key = key;
    this.value = value;
    this.hash = hash;
    this.next = null;
  }


}
