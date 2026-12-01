import java.util.*;
public class DirectorySizeCalculator {
    static class Node {
        String name; long sizeKB; boolean directory; List<Node> children = new ArrayList<>();
        Node(String n,long s,boolean d){name=n;sizeKB=s;directory=d;}
        static Node file(String n,long s){return new Node(n,s,false);}
        static Node dir(String n,Node... c){Node x=new Node(n,0,true);x.children.addAll(Arrays.asList(c));return x;}
    }
    static long recursive(Node n) {
        if (!n.directory) return n.sizeKB; // base case: file
        long sum=0;
        for(Node child:n.children) sum+=recursive(child); // recursive case
        return sum;
    }
    static long iterative(Node root) {
        long sum=0; Deque<Node> st=new ArrayDeque<>(); st.push(root);
        while(!st.isEmpty()){Node n=st.pop();if(n.directory)st.addAll(n.children);else sum+=n.sizeKB;}
        return sum;
    }
    public static void main(String[] args) {
        Node project=Node.dir("project",
            Node.dir("src",Node.file("main.java",100),Node.file("utils.java",50)),
            Node.dir("docs",Node.file("readme.txt",10),Node.dir("guides",Node.file("setup.pdf",200))),
            Node.file("config.xml",20));
        System.out.println("Recursive total: "+recursive(project)+" KB");
        System.out.println("Iterative total: "+iterative(project)+" KB");
    }
}
