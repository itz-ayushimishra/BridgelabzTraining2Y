import java.util.*;
public class RoundRobinSchedulingCLL {
    static class Process {int id,burst,remaining,priority;Process next;
        Process(int i,int b,int p){id=i;burst=b;remaining=b;priority=p;}}
    private Process tail;private int size;
    public void addProcess(int id,int burst,int priority){
        if(burst<=0)throw new IllegalArgumentException("Burst time must be positive.");
        Process x=new Process(id,burst,priority);
        if(tail==null){tail=x;x.next=x;}else{x.next=tail.next;tail.next=x;tail=x;}size++;
    }
    private void displayQueue(){if(tail==null){System.out.println("Queue empty");return;}
        Process p=tail.next;do{System.out.print("P"+p.id+"("+p.remaining+") ");p=p.next;}while(p!=tail.next);System.out.println();}
    public void simulate(int quantum){
        if(quantum<=0)throw new IllegalArgumentException("Time quantum must be positive.");
        if(tail==null){System.out.println("No processes.");return;}
        Map<Integer,Integer> completion=new LinkedHashMap<>();int time=0;
        Process prev=tail,current=tail.next;
        System.out.println("Initial queue:");displayQueue();
        while(size>0){
            int run=Math.min(quantum,current.remaining);current.remaining-=run;time+=run;
            if(current.remaining==0){
                completion.put(current.id,time);
                if(size==1){tail=null;current=null;prev=null;size=0;}
                else{prev.next=current.next;if(current==tail)tail=prev;current=prev.next;size--;}
            }else{prev=current;current=current.next;}
            System.out.print("After time "+time+": ");displayQueue();
        }
        double totalWait=0,totalTurn=0;
        // Original burst values are retained in a map below in a typical run.
        // completion time - burst time = waiting time for all arrivals at time zero.
        // Reconstruct burst from completion records is not possible, so use stored originals.
        for(Map.Entry<Integer,Integer> e:completion.entrySet()){
            int burst=originalBurst.get(e.getKey());int turn=e.getValue();totalTurn+=turn;totalWait+=turn-burst;
        }
        System.out.printf("Average waiting time: %.2f%n",totalWait/completion.size());
        System.out.printf("Average turnaround time: %.2f%n",totalTurn/completion.size());
    }
    private final Map<Integer,Integer> originalBurst=new HashMap<>();
    public void add(int id,int burst,int priority){addProcess(id,burst,priority);originalBurst.put(id,burst);}
    public static void main(String[] args){RoundRobinSchedulingCLL rr=new RoundRobinSchedulingCLL();
        rr.add(1,5,1);rr.add(2,3,2);rr.add(3,8,1);rr.simulate(2);}
}
