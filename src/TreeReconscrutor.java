package com.aula.classes; 

import com.aula.classes.TreeNode;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

public class TreeReconstructor {
    
    private static int preIndex = 0;
    
    public static <T> TreeNode<T> reconstructTree(T[] pre, T[] in) {
        preIndex = 0;
        
        Map<T, Integer> inMap = new HashMap<>();
        for (int i = 0; i < in.length; i++) {
            inMap.put(in[i], i);
        }
        
        return buildTree(pre, in, 0, in.length - 1, inMap);
    }

    
    private static <T> TreeNode<T> buildTree(T[] pre, T[] in, int inStart, int inEnd, Map<T, Integer> inMap) {
        
        if (inStart > inEnd) {
            return null;
        }

        
        T currentValue = pre[preIndex++];
        TreeNode<T> node = new TreeNode<>(currentValue); 

        
        if (inStart == inEnd) {
            return node;
        }

        
        int inIndex = inMap.get(currentValue);

        
        node.left = buildTree(pre, in, inStart, inIndex - 1, inMap);
        node.right = buildTree(pre, in, inIndex + 1, inEnd, inMap);

        return node;
    }

    
    public static <T> void postOrderTraversal(TreeNode<T> n, Consumer<T> act) {
        if (n == null) return;
        postOrderTraversal(n.left, act);
        postOrderTraversal(n.right, act);
        act.accept(n.value);
    }
}