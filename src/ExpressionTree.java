package com.aula.classes; 

import com.aula.classes.TreeNode;
import java.util.Stack;
import java.util.function.Consumer;


public class ExpressionTree {

    
    public static TreeNode<Character> buildExpressionTree(String expression) {
        Stack<TreeNode<Character>> operands = new Stack<>(); 
        Stack<Character> operators = new Stack<>(); 

        for (char c : expression.toCharArray()) {
            if (c == '(' || c == ' ') {
                continue; 
            
            } else if (c == '+' || c == '-' || c == '*' || c == '/') {
                operators.push(c);
            
            } else if (c == ')') {
                
                char op = operators.pop();
                
                TreeNode<Character> right = operands.pop();
                TreeNode<Character> left = operands.pop();
                
                TreeNode<Character> opNode = new TreeNode<>(op); 
                opNode.left = left;
                opNode.right = right;
                
                operands.push(opNode); 
            
            } else {
                
                operands.push(new TreeNode<>(c));
            }
        }
        
        
        return operands.pop();
    }

    
    public static void infixTraversal(TreeNode<Character> n, Consumer<String> act) {
        if (n == null) return;

       
        if (n.left != null || n.right != null) {
            act.accept("(");
        }
        
        infixTraversal(n.left, act);
        act.accept(String.valueOf(n.value));
        infixTraversal(n.right, act);

        if (n.left != null || n.right != null) {
            act.accept(")");
        }
    }

    
    public static int evaluate(TreeNode<Character> n) {
        if (n == null) return 0;

        
        if (n.left == null && n.right == null) {
            if (!Character.isDigit(n.value)) {
                 throw new IllegalArgumentException("Não é possível avaliar. Operando não é um dígito: " + n.value);
            }
            return Character.getNumericValue(n.value);
        }
        
       
        int leftVal = evaluate(n.left);
        int rightVal = evaluate(n.right);
        
        switch (n.value) {
            case '+': return leftVal + rightVal;
            case '-': return leftVal - rightVal;
            case '*': return leftVal * rightVal;
            case '/': 
                if (rightVal == 0) throw new ArithmeticException("Divisão por zero");
                return leftVal / rightVal;
            default: 
                throw new IllegalArgumentException("Operador desconhecido: " + n.value);
        }
    }
}