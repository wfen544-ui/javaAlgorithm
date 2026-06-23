package com.algorithms.datastructures;

import java.util.ArrayList;
import java.util.List;

/**
 * Generic Binary Search Tree with insert, search, delete, and traversals.
 */
public class BinarySearchTree<T extends Comparable<T>> {

    private static class Node<T> {
        T data;
        Node<T> left, right;
        Node(T data) { this.data = data; }
    }

    private Node<T> root;

    public void insert(T data) { root = insert(root, data); }

    private Node<T> insert(Node<T> node, T data) {
        if (node == null) return new Node<>(data);
        int cmp = data.compareTo(node.data);
        if (cmp < 0) node.left = insert(node.left, data);
        else if (cmp > 0) node.right = insert(node.right, data);
        return node;
    }

    public boolean contains(T data) { return contains(root, data); }

    private boolean contains(Node<T> node, T data) {
        if (node == null) return false;
        int cmp = data.compareTo(node.data);
        if (cmp == 0) return true;
        return cmp < 0 ? contains(node.left, data) : contains(node.right, data);
    }

    public void delete(T data) { root = delete(root, data); }

    private Node<T> delete(Node<T> node, T data) {
        if (node == null) return null;
        int cmp = data.compareTo(node.data);
        if (cmp < 0) { node.left = delete(node.left, data); }
        else if (cmp > 0) { node.right = delete(node.right, data); }
        else {
            if (node.left == null) return node.right;
            if (node.right == null) return node.left;
            // Replace with in-order successor (min of right subtree)
            Node<T> min = node.right;
            while (min.left != null) min = min.left;
            node.data = min.data;
            node.right = delete(node.right, min.data);
        }
        return node;
    }

    /** In-order traversal (sorted order). */
    public List<T> inOrder() {
        List<T> result = new ArrayList<>();
        inOrder(root, result);
        return result;
    }
    private void inOrder(Node<T> node, List<T> result) {
        if (node == null) return;
        inOrder(node.left, result);
        result.add(node.data);
        inOrder(node.right, result);
    }

    /** Pre-order traversal. */
    public List<T> preOrder() {
        List<T> result = new ArrayList<>();
        preOrder(root, result);
        return result;
    }
    private void preOrder(Node<T> node, List<T> result) {
        if (node == null) return;
        result.add(node.data);
        preOrder(node.left, result);
        preOrder(node.right, result);
    }

    /** Post-order traversal. */
    public List<T> postOrder() {
        List<T> result = new ArrayList<>();
        postOrder(root, result);
        return result;
    }
    private void postOrder(Node<T> node, List<T> result) {
        if (node == null) return;
        postOrder(node.left, result);
        postOrder(node.right, result);
        result.add(node.data);
    }

    public int height() { return height(root); }
    private int height(Node<T> node) {
        if (node == null) return 0;
        return 1 + Math.max(height(node.left), height(node.right));
    }
}
