package ders12;

import java.util.HashMap;

public class Main {
  public static void main(String[] args) {
    HashMap<Integer, String> hashMap = new HashMap<>();
//    hashMap.put(1, "Revan");
//    hashMap.put(2, "Revan");
//    hashMap.put(1, "Revan1");
//
//    System.out.println(hashMap);

    MyHashMap<Integer, String> myHashMap = new MyHashMap<>();

    for (int i = 1; i < 20; i++) {
      myHashMap.put(i, "name_" + i);
    }

    System.out.println(myHashMap);
    System.out.println("------------------");
    System.out.println(myHashMap.get(19));
    System.out.println("------------------");
    System.out.println(myHashMap.remove(19));
    System.out.println("------------------");
    System.out.println(myHashMap);
    System.out.println("------------------");
    System.out.println(myHashMap.getSize());
    System.out.println("------------------");
    System.out.println(myHashMap.keySet());
    System.out.println("------------------");
    System.out.println(myHashMap.containsKey(20));
    System.out.println("------------------");
    myHashMap.removeAll();
    System.out.println(myHashMap);
  }
}
