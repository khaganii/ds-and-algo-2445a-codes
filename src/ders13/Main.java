package ders13;

import java.util.HashSet;
import java.util.Set;

public class Main {
  public static void main(String[] args) {
    Set<Integer> hashSet = new HashSet<>();

    MyHashSet<Integer> myHashSet = new MyHashSet<>();
    for (int i = 1; i < 20; i++) {
      myHashSet.add(i);
    }

    System.out.println(myHashSet);
    System.out.println("------------------");
    System.out.println(myHashSet.remove(18));
    System.out.println("------------------");
    System.out.println(myHashSet);
    System.out.println("------------------");
    System.out.println(myHashSet.getSize());
    System.out.println("------------------");
    System.out.println(myHashSet.isEmpty());
    System.out.println("------------------");
    System.out.println(myHashSet.contains(100));
    System.out.println("------------------");
    myHashSet.removeAll();
    System.out.println(myHashSet);
  }
}
