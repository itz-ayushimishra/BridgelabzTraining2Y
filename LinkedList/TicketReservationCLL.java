public class TicketReservationCLL {
    static class Ticket {int id,seat;String customer,movie,bookingTime;Ticket next;
        Ticket(int i,String c,String m,int s,String time){id=i;customer=c;movie=m;seat=s;bookingTime=time;}}
    private Ticket tail;private int count;
    public void addTicket(int id,String customer,String movie,int seat,String time){
        Ticket x=new Ticket(id,customer,movie,seat,time);
        if(tail==null){tail=x;x.next=x;}else{x.next=tail.next;tail.next=x;tail=x;}count++;
    }
    public boolean removeTicket(int id){
        if(tail==null)return false;Ticket prev=tail,p=tail.next;
        do{if(p.id==id){if(count==1)tail=null;else{prev.next=p.next;if(p==tail)tail=prev;}p.next=null;count--;return true;}
            prev=p;p=p.next;}while(p!=tail.next);return false;
    }
    public void searchCustomer(String name){search(name,true);}
    public void searchMovie(String name){search(name,false);}
    private void search(String value,boolean customer){
        if(tail==null){System.out.println("No tickets.");return;}boolean found=false;Ticket p=tail.next;
        do{String field=customer?p.customer:p.movie;if(field.equalsIgnoreCase(value)){print(p);found=true;}p=p.next;}while(p!=tail.next);
        if(!found)System.out.println("No matching ticket.");
    }
    private void print(Ticket t){System.out.printf("Ticket %d | %s | %s | Seat %d | %s%n",t.id,t.customer,t.movie,t.seat,t.bookingTime);}
    public void display(){if(tail==null){System.out.println("No booked tickets.");return;}
        Ticket p=tail.next;do{print(p);p=p.next;}while(p!=tail.next);}
    public int totalBooked(){return count;}
    public static void main(String[] args){TicketReservationCLL t=new TicketReservationCLL();
        t.addTicket(501,"Aarav","Interstellar",12,"18:30");t.addTicket(502,"Diya","Interstellar",13,"18:32");
        t.addTicket(503,"Kabir","Dune",4,"19:00");t.display();t.searchMovie("Interstellar");
        t.removeTicket(502);System.out.println("Booked tickets: "+t.totalBooked());}
}
