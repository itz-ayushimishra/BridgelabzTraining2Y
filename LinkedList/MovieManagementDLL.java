public class MovieManagementDLL {
    static class Movie {
        String title,director; int year; double rating; Movie prev,next;
        Movie(String t,String d,int y,double r){title=t;director=d;year=y;rating=r;}
    }
    private Movie head,tail;
    public void addFirst(String t,String d,int y,double r){
        Movie x=new Movie(t,d,y,r); x.next=head;
        if(head!=null)head.prev=x; else tail=x; head=x;
    }
    public void addLast(String t,String d,int y,double r){
        Movie x=new Movie(t,d,y,r); x.prev=tail;
        if(tail!=null)tail.next=x; else head=x; tail=x;
    }
    // 0-based insertion position.
    public boolean addAt(int i,String t,String d,int y,double r){
        if(i<0)return false; if(i==0){addFirst(t,d,y,r);return true;}
        Movie p=head; for(int k=0;p!=null && k<i;k++)p=p.next;
        if(p==null){if(i==size()){addLast(t,d,y,r);return true;}return false;}
        Movie x=new Movie(t,d,y,r); x.prev=p.prev; x.next=p;
        p.prev.next=x; p.prev=x; return true;
    }
    public int size(){int n=0;for(Movie p=head;p!=null;p=p.next)n++;return n;}
    public boolean remove(String title){
        Movie p=findTitle(title); if(p==null)return false;
        if(p.prev!=null)p.prev.next=p.next;else head=p.next;
        if(p.next!=null)p.next.prev=p.prev;else tail=p.prev;
        p.next=p.prev=null; return true;
    }
    private Movie findTitle(String title){
        for(Movie p=head;p!=null;p=p.next)if(p.title.equalsIgnoreCase(title))return p;
        return null;
    }
    public void searchDirector(String director){
        boolean found=false;
        for(Movie p=head;p!=null;p=p.next)if(p.director.equalsIgnoreCase(director)){print(p);found=true;}
        if(!found)System.out.println("No matching movies.");
    }
    public void searchRating(double rating){
        boolean found=false;
        for(Movie p=head;p!=null;p=p.next)if(Double.compare(p.rating,rating)==0){print(p);found=true;}
        if(!found)System.out.println("No matching movies.");
    }
    public boolean updateRating(String title,double rating){
        Movie p=findTitle(title);if(p==null)return false;p.rating=rating;return true;
    }
    private void print(Movie p){System.out.printf("%s | %s | %d | %.1f%n",p.title,p.director,p.year,p.rating);}
    public void displayForward(){for(Movie p=head;p!=null;p=p.next)print(p);}
    public void displayReverse(){for(Movie p=tail;p!=null;p=p.prev)print(p);}
    public static void main(String[] args){
        MovieManagementDLL m=new MovieManagementDLL();
        m.addFirst("Inception","Christopher Nolan",2010,8.8);
        m.addLast("3 Idiots","Rajkumar Hirani",2009,8.4);
        m.addAt(1,"Interstellar","Christopher Nolan",2014,8.7);
        System.out.println("Forward:");m.displayForward();
        System.out.println("Reverse:");m.displayReverse();
        m.updateRating("Inception",9.0);m.remove("3 Idiots");
    }
}
