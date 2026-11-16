public class TaskSchedulerCLL {
    static class Task {
        int id,priority; String name,dueDate; Task next;
        Task(int i,String n,int p,String d){id=i;name=n;priority=p;dueDate=d;}
    }
    private Task tail,current; private int size;
    private Task head(){return tail==null?null:tail.next;}
    public void addFirst(int id,String name,int priority,String due){
        Task x=new Task(id,name,priority,due);
        if(tail==null){tail=x;x.next=x;}else{x.next=tail.next;tail.next=x;}
        size++;if(current==null)current=x;
    }
    public void addLast(int id,String name,int priority,String due){
        addFirst(id,name,priority,due);tail=tail.next;
    }
    // 0-based insertion position.
    public boolean addAt(int index,int id,String name,int priority,String due){
        if(index<0||index>size)return false;
        if(index==0){addFirst(id,name,priority,due);return true;}
        if(index==size){addLast(id,name,priority,due);return true;}
        Task p=head();for(int i=0;i<index-1;i++)p=p.next;
        Task x=new Task(id,name,priority,due);x.next=p.next;p.next=x;size++;return true;
    }
    public boolean remove(int id){
        if(tail==null)return false;
        Task prev=tail,p=head();
        do{
            if(p.id==id){
                if(size==1){tail=current=null;}
                else{prev.next=p.next;if(p==tail)tail=prev;if(p==current)current=p.next;}
                p.next=null;size--;return true;
            }
            prev=p;p=p.next;
        }while(p!=head());
        return false;
    }
    public void viewCurrentAndAdvance(){
        if(current==null){System.out.println("No tasks.");return;}
        System.out.println("Current task: "+current.id+" - "+current.name+" (priority "+current.priority+")");
        current=current.next;
    }
    public void searchPriority(int priority){
        if(tail==null){System.out.println("No tasks.");return;}
        Task p=head();do{if(p.priority==priority)print(p);p=p.next;}while(p!=head());
    }
    private void print(Task t){System.out.printf("%d | %s | priority %d | due %s%n",t.id,t.name,t.priority,t.dueDate);}
    public void display(){
        if(tail==null){System.out.println("No tasks.");return;}
        Task p=head();do{print(p);p=p.next;}while(p!=head());
    }
    public static void main(String[] args){
        TaskSchedulerCLL q=new TaskSchedulerCLL();
        q.addLast(1,"Assignment",2,"2026-11-20");q.addFirst(2,"Revision",1,"2026-11-18");
        q.addAt(1,3,"Project",3,"2026-11-25");q.display();q.viewCurrentAndAdvance();
    }
}
