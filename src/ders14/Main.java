package ders14;

public class Main {
  public static void main(String[] args) {

    MyBinarySearchTree<Integer> binarySearchTree = new MyBinarySearchTree();

    binarySearchTree.insert(10);
    binarySearchTree.insert(4);
    binarySearchTree.insert(12);
    binarySearchTree.insert(15);
    binarySearchTree.insert(1);
    binarySearchTree.insert(6);
    binarySearchTree.insert(11);

    System.out.println(binarySearchTree.toString(OrderType.IN));
    System.out.println(binarySearchTree.toString(OrderType.PRE));
    System.out.println(binarySearchTree.toString(OrderType.POST));

    System.out.println(binarySearchTree.search(6));
    System.out.println(binarySearchTree.search(20));

    binarySearchTree.remove(6);
    System.out.println(binarySearchTree.toString(OrderType.IN));


  }
}
