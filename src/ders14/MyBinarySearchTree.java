package ders14;

public class MyBinarySearchTree<T extends Comparable<T>> {

  private TreeNode<T> root;

  public MyBinarySearchTree(){
    this.root = null;
  }

  public void insert(T value) {
    root = insert(root, value);
  }

  private TreeNode<T> insert(TreeNode<T> root, T value) {
    if(root == null) {
      return new TreeNode<>(value);
    }
    int comparison = value.compareTo(root.value);

    if (comparison < 0) {
      root.left = insert(root.left, value);
    } else if (comparison > 0) {
      root.right = insert(root.right, value);
    }
    return root;
  }


  public String toString(OrderType orderType) {
    StringBuilder sb = new StringBuilder();
    sb.append("[");
    switch (orderType) {
      case IN -> toStringIn(sb, root);
      case PRE -> toStringPre(sb, root);
      case POST -> toStringPost(sb, root);
      default -> toStringPre(sb, root);
    }
    sb.append("]");
    return sb.toString();
  }

  private void toStringPost(StringBuilder sb, TreeNode<T> root) {
    if(root == null) {
      return;
    }
    toStringPost(sb, root.left);
    toStringPost(sb, root.right);
    sb.append(root.value).append(" ,");
  }

  private void toStringIn(StringBuilder sb, TreeNode<T> root) {
    if(root == null) {
      return;
    }
    toStringIn(sb, root.left);
    sb.append(root.value).append(" ,");
    toStringIn(sb, root.right);
  }

  private void toStringPre(StringBuilder sb, TreeNode<T> root) {
    if(root == null) {
      return;
    }
    sb.append(root.value).append(" ,");
    toStringPre(sb, root.left);
    toStringPre(sb, root.right);
  }

  public boolean search(T value) {
    return search(root, value);
  }

  private boolean search(TreeNode<T> root, T value) {
    if (root == null) return false;

    int comparison = value.compareTo(root.value);
    if(comparison > 0) {
      return search(root.right, value);
    }else if(comparison<0){
      return search(root.left, value);
    }
    return true;
  }

  public void remove(T value) {
    root = remove(root, value);
  }

  private TreeNode<T> remove(TreeNode<T> root, T value) {
    if (root == null) {
      return null;
    }

    int comparison = value.compareTo(root.value);

    if (comparison < 0) {
      root.left = remove(root.left, value);
    } else if (comparison > 0) {
      root.right = remove(root.right, value);
    } else {
      if (root.left == null) {
        return root.right;
      } else if (root.right == null) {
        return root.left;
      }

      TreeNode<T> successor = findMin(root.right);
      root.value = successor.value;
      root.right = remove(root.right, successor.value);
    }
    return root;
  }

  private TreeNode<T> findMin(TreeNode<T> root) {
    while (root.left != null) {
      root = root.left;
    }
    return root;
  }
}
