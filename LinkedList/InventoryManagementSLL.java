public class InventoryManagementSLL {
    static class Item {String name;int id,quantity;double price;Item next;
        Item(String n,int i,int q,double p){name=n;id=i;quantity=q;price=p;}}
    private Item head;
    public void addFirst(String n,int id,int q,double p){Item x=new Item(n,id,q,p);x.next=head;head=x;}
    public void addLast(String n,int id,int q,double p){Item x=new Item(n,id,q,p);if(head==null){head=x;return;}Item t=head;while(t.next!=null)t=t.next;t.next=x;}
    public boolean addAt(int index,String n,int id,int q,double p){
        if(index<0)return false;if(index==0){addFirst(n,id,q,p);return true;}
        Item t=head;for(int i=0;t!=null&&i<index-1;i++)t=t.next;if(t==null)return false;
        Item x=new Item(n,id,q,p);x.next=t.next;t.next=x;return true;
    }
    public boolean remove(int id){
        if(head==null)return false;if(head.id==id){head=head.next;return true;}
        Item t=head;while(t.next!=null&&t.next.id!=id)t=t.next;
        if(t.next==null)return false;t.next=t.next.next;return true;
    }
    private Item findId(int id){for(Item t=head;t!=null;t=t.next)if(t.id==id)return t;return null;}
    public boolean updateQuantity(int id,int q){Item t=findId(id);if(t==null)return false;t.quantity=q;return true;}
    public void searchId(int id){Item t=findId(id);if(t==null)System.out.println("Item not found.");else print(t);}
    public void searchName(String name){boolean f=false;for(Item t=head;t!=null;t=t.next)if(t.name.equalsIgnoreCase(name)){print(t);f=true;}if(!f)System.out.println("Item not found.");}
    public double totalValue(){double sum=0;for(Item t=head;t!=null;t=t.next)sum+=t.price*t.quantity;return sum;}
    // Bubble sort swaps item data; ascending=true gives ascending order.
    public void sortByName(boolean ascending){
        for(Item end=null;end!=head;){Item p=head;Item last=null;while(p.next!=end){
            int c=p.name.compareToIgnoreCase(p.next.name);
            if((ascending&&c>0)||(!ascending&&c<0))swap(p,p.next);
            last=p;p=p.next;}end=last;}
    }
    public void sortByPrice(boolean ascending){
        for(Item end=null;end!=head;){Item p=head;Item last=null;while(p.next!=end){
            int c=Double.compare(p.price,p.next.price);
            if((ascending&&c>0)||(!ascending&&c<0))swap(p,p.next);
            last=p;p=p.next;}end=last;}
    }
    private void swap(Item a,Item b){String n=a.name;a.name=b.name;b.name=n;int id=a.id;a.id=b.id;b.id=id;
        int q=a.quantity;a.quantity=b.quantity;b.quantity=q;double p=a.price;a.price=b.price;b.price=p;}
    private void print(Item t){System.out.printf("%s | ID %d | Qty %d | Price %.2f%n",t.name,t.id,t.quantity,t.price);}
    public void display(){for(Item t=head;t!=null;t=t.next)print(t);}
    public static void main(String[] args){
        InventoryManagementSLL x=new InventoryManagementSLL();
        x.addLast("Keyboard",101,5,750);x.addLast("Mouse",102,10,350);x.addFirst("Monitor",103,2,8500);
        x.sortByPrice(true);x.display();System.out.printf("Total inventory value: %.2f%n",x.totalValue());
    }
}
