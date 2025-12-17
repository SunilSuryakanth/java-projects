import java.util.*;

public class AdjacencyList {
    public static void main(String[] args) {
        /* Adjacency list = An array/arraylist of linkedList.
           Each LinkedList has a unique node at the head.
           All adjacent neighbors to that node are added to that node's linkedList
           runtime complexity to check an edge: O(v)
           space complexity: O(n+e)
         */
        Graph graph = new Graph();
        graph.addNode(new Node('A'));
        graph.addNode(new Node('B'));
        graph.addNode(new Node('C'));
        graph.addNode(new Node('D'));
        graph.addNode(new Node('E'));

        graph.addEdge(0, 1);
        graph.addEdge(1, 2);
        graph.addEdge(1, 4);
        graph.addEdge(2, 3);
        graph.addEdge(2, 4);
        graph.addEdge(4, 0);
        graph.addEdge(4, 2);

        graph.print();
    }
    static class Graph {
        ArrayList<LinkedList<Node>> alist;
        Graph() {
            alist = new ArrayList<>();
        }
        public void addNode(Node node) {
            LinkedList<Node> currentList = new LinkedList<>();
            currentList.add(node);
            alist.add(currentList);
        }
        public void addEdge(int src, int dst) {
            LinkedList<Node> currList = alist.get(src);
            Node dstNode = alist.get(dst).get(0);
            currList.add(dstNode);
        }
        public boolean checkEdge(int src, int dst) {
            LinkedList<Node> currList = alist.get(src);
            Node dstNode = alist.get(dst).get(0);
           for (Node node : currList) {
               if (node == dstNode) {
                   return true;
               }
           }
           return false;
        }
        public void print() {
            for (LinkedList<Node> currList: alist) {
                for (Node node : currList) {
                    System.out.print(node.data + " ->");
                }
                System.out.println();
            }
        }
    }
    static class Node {
        char data;
        Node(char data) {
            this.data = data;
        }
    }
}
