public class LibraryManagementDLL {
    static class Book {String title,author,genre;int id;boolean available;Book prev,next;
        Book(String t,String a,String g,int i,boolean v){title=t;author=a;genre=g;id=i;available=v;}}
    private Book head,tail;private int count;
    public void addFirst(String t,String a,String g,int id,boolean v){Book x=new Book(t,a,g,id,v);x.next=head;if(head!=null)head.prev=x;else tail=x;head=x;count++;}
    public void addLast(String t,String a,String g,int id,boolean v){Book x=new Book(t,a,g,id,v);x.prev=tail;if(tail!=null)tail.next=x;else head=x;tail=x;count++;}
    // 0-based insertion position.
    public boolean addAt(int i,String t,String a,String g,int id,boolean v){
        if(i<0||i>count)return false;if(i==0){addFirst(t,a,g,id,v);return true;}if(i==count){addLast(t,a,g,id,v);return true;}
        Book p=head;for(int k=0;k<i;k++)p=p.next;Book x=new Book(t,a,g,id,v);
        x.prev=p.prev;x.next=p;p.prev.next=x;p.prev=x;count++;return true;
    }
    public boolean remove(int id){Book p=findId(id);if(p==null)return false;
        if(p.prev!=null)p.prev.next=p.next;else head=p.next;
        if(p.next!=null)p.next.prev=p.prev;else tail=p.prev;
        p.next=p.prev=null;count--;return true;}
    private Book findId(int id){for(Book p=head;p!=null;p=p.next)if(p.id==id)return p;return null;}
    public void searchTitle(String title){boolean f=false;for(Book p=head;p!=null;p=p.next)if(p.title.equalsIgnoreCase(title)){print(p);f=true;}if(!f)System.out.println("Book not found.");}
    public void searchAuthor(String author){boolean f=false;for(Book p=head;p!=null;p=p.next)if(p.author.equalsIgnoreCase(author)){print(p);f=true;}if(!f)System.out.println("Book not found.");}
    public boolean updateAvailability(int id,boolean available){Book p=findId(id);if(p==null)return false;p.available=available;return true;}
    private void print(Book p){System.out.printf("%s | %s | %s | ID %d | %s%n",p.title,p.author,p.genre,p.id,p.available?"Available":"Issued");}
    public void displayForward(){for(Book p=head;p!=null;p=p.next)print(p);}
    public void displayReverse(){for(Book p=tail;p!=null;p=p.prev)print(p);}
    public int countBooks(){return count;}
    public static void main(String[] args){LibraryManagementDLL l=new LibraryManagementDLL();
        l.addFirst("The Alchemist","Paulo Coelho","Fiction",1,true);l.addLast("Wings of Fire","A.P.J. Abdul Kalam","Autobiography",2,true);
        l.addAt(1,"1984","George Orwell","Dystopian",3,false);l.displayForward();
        System.out.println("Total books: "+l.countBooks());System.out.println("Reverse:");l.displayReverse();}
}
