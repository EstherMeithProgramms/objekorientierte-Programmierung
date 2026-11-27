package org.example;

public class BinaryTree {
    private BinaryNode root;

    public BinaryTree(int value) {
        root=new BinaryNode(value);
    }

    public BinaryTree() {
        root=null;
    }

    public boolean contains(int value) {
        BinaryNode current= root;
        while(current!=null){
            if(current==null){
                return false;
            } else if(current.value == value){
                return true;
            } else if(value<current.value){
                current=current.leftSon;
            } else{
                current=current.rightSon;
            }
        }
        return false;
    }

    public void insert(int value) {
        BinaryNode current=root;
        BinaryNode parent=null;
        if(root==null){
            root= new BinaryNode(value);
            return;
        }
        while(current != null){
            parent=current;
            if(value==current.value) {
                return;
            }else if(value<current.value){
                current=current.leftSon;
            }else{
                current=current.rightSon;
            }
        }
        if(value < parent.value){
           parent.leftSon=new BinaryNode(value);
        }else{
            parent.rightSon=new BinaryNode(value);
        }

    }

    public void inorder(BinaryNode node){
        if(node==null){
            return;
        }
        inorder(node.leftSon);
        System.out.println(node.value);
        inorder(node.rightSon);
    }
    public void inorder() {
        inorder(root);
    }

    private static class BinaryNode {
        private BinaryNode leftSon, rightSon;
        private int value;

        public BinaryNode(int value) {
            this.value = value;
        }
    }
}
