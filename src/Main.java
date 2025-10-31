package com.aula;

import com.aula.classes.BinarySearchTree;
import com.aula.classes.ExpressionTree;
import com.aula.classes.TreeNode;
import com.aula.classes.TreeReconstructor;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        
        
        BinarySearchTree<Integer> bst = new BinarySearchTree<>();
        
        for (int v : Arrays.asList(9,7,15,3,1,10,19,14,2,5)){
            bst.add(v);
        }

        System.out.println("--- Árvore Original (BST) ---");
        bst.printArvore(0);
        System.out.println("Valores em Ordem: "+ bst); 

        System.out.println("\n--- Instrução 1: Funções Adicionais ---");
        
       
        System.out.print("Nós Folhas (em ordem): ");
        bst.printLeafNodesInOrder(x -> System.out.print(x + " ")); 
        System.out.println();

       
        System.out.println("Nós com 1 filho: " + bst.countNodesWithOneChild());

        
        System.out.print("Nós no Nível 2: ");
        bst.printNodesAtLevel(2, x -> System.out.print(x + " ")); 
        System.out.println();


        System.out.println("\n--- Instrução 2: Adaptações ---");
        
        System.out.println("Altura (calculada recursivamente): " + bst.calculateRecursiveHeight()); 
        
        System.out.println("É Estritamente Binária? " + bst.isStrictlyBinary()); 
        
        System.out.println("É Completa? " + bst.isComplete()); 

        System.out.println("\n--- Instrução 4: Cálculos (Integer) ---");
        
        System.out.println("Soma de todos os valores: " + bst.sumAllValues()); 
        
        System.out.println("Soma dos nós folhas: " + bst.sumLeafValues());
        
        System.out.println("Diferença (Soma Esq - Soma Dir): " + bst.sumSubtreeDifference());

        System.out.println("\n--- Instrução 7: Árvores Idênticas ---");
        BinarySearchTree<Integer> bst2 = new BinarySearchTree<>();
        for (int v : Arrays.asList(9,7,15,3,1,10,19,14,2,5)){
            bst2.add(v);
        }
        BinarySearchTree<Integer> bst3 = new BinarySearchTree<>();
        bst3.add(1); bst3.add(2);
        
        System.out.println("BST1 é idêntica a BST2? (1=sim, 0=não): " + bst.isIdentical(bst2)); // 1
        System.out.println("BST1 é idêntica a BST3? (1=sim, 0=não): " + bst.isIdentical(bst3)); // 0


        System.out.println("\n--- Instrução 3: Espelhamento ---");
        System.out.println("Caminhamento Central (In-Order) ANTES: " + bst);
        bst.mirror();
        System.out.println("Caminhamento Central (In-Order) DEPOIS do espelhamento: " + bst);
        System.out.println("(Árvore espelhada):");
        bst.printArvore(0);
        


        System.out.println("\n-------------------------------------------");
        System.out.println("--- Demonstração das Instruções 5 e 6 ---");
        System.out.println("-------------------------------------------");

        System.out.println("\n--- Instrução 5: Reconstrução de Árvore ---");
        
        String[] preOrder = {"F", "B", "A", "D", "C", "E", "G", "I", "H"};
        String[] inOrder  = {"A", "B", "C", "D", "E", "F", "G", "H", "I"};
        
        TreeNode<String> reconstructedRoot = TreeReconstructor.reconstructTree(preOrder, inOrder);
        
        System.out.println("Árvore reconstruída (usando Post-Order para verificar):");
        System.out.print("Caminhamento Pós-Fixado: ");
        TreeReconstructor.postOrderTraversal(reconstructedRoot, x -> System.out.print(x + " "));
        System.out.println(); 


        System.out.println("\n--- Instrução 6: Árvore de Expressão ---");
        String expression = "((5+2)*(8-3))"; 
        
        TreeNode<Character> expressionRoot = ExpressionTree.buildExpressionTree(expression);

        System.out.print("Expressão Infixa (reconstruída): ");
        ExpressionTree.infixTraversal(expressionRoot, System.out::print);
        System.out.println();

        try {
            System.out.println("Resultado do cálculo: " + ExpressionTree.evaluate(expressionRoot));
        } catch (Exception e) {
            System.err.println("Erro ao calcular: " + e.getMessage());
        }
    }
}