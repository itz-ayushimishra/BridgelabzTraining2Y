public class UndoRedoTextEditorDLL {
    static class State {String text;State prev,next;State(String t){text=t;}}
    private State head,current,tail;private int size;private final int limit;
    public UndoRedoTextEditorDLL(int limit){if(limit<1)throw new IllegalArgumentException("Limit must be positive.");this.limit=limit;
        head=tail=current=new State("");size=1;}
    public void apply(String newText){
        // A new edit discards the redo branch.
        State p=current.next;while(p!=null){State next=p.next;p.prev=p.next=null;p=next;}
        current.next=null;tail=current;
        State x=new State(newText);x.prev=current;current.next=x;current=x;tail=x;size++;
        while(size>limit){State old=head;head=head.next;head.prev=null;old.next=null;size--;}
    }
    public String undo(){if(current.prev!=null)current=current.prev;return current.text;}
    public String redo(){if(current.next!=null)current=current.next;return current.text;}
    public String currentText(){return current.text;}
    public void display(){System.out.println("Current text: "+current.text);}
    public static void main(String[] args){UndoRedoTextEditorDLL e=new UndoRedoTextEditorDLL(10);
        e.apply("Hello");e.apply("Hello world");e.apply("Hello world!");
        System.out.println(e.undo());System.out.println(e.undo());System.out.println(e.redo());
        e.apply("New text");e.display();}
}
