public class StudentRecordSLL {
    static class Student {
        int roll; String name; int age; char grade; Student next;
        Student(int roll, String name, int age, char grade) {
            this.roll=roll; this.name=name; this.age=age; this.grade=grade;
        }
    }
    private Student head;

    public void addFirst(int r,String n,int a,char g) {
        Student x=new Student(r,n,a,g); x.next=head; head=x;
    }
    public void addLast(int r,String n,int a,char g) {
        Student x=new Student(r,n,a,g);
        if(head==null){head=x;return;}
        Student p=head; while(p.next!=null)p=p.next; p.next=x;
    }
    // Positions are 0-based: 0 means insert at the beginning.
    public boolean addAt(int index,int r,String n,int a,char g) {
        if(index<0)return false;
        if(index==0){addFirst(r,n,a,g);return true;}
        Student p=head;
        for(int i=0;p!=null && i<index-1;i++)p=p.next;
        if(p==null)return false;
        Student x=new Student(r,n,a,g); x.next=p.next; p.next=x; return true;
    }
    public boolean delete(int roll) {
        if(head==null)return false;
        if(head.roll==roll){head=head.next;return true;}
        Student p=head;
        while(p.next!=null && p.next.roll!=roll)p=p.next;
        if(p.next==null)return false;
        p.next=p.next.next; return true;
    }
    public Student search(int roll) {
        for(Student p=head;p!=null;p=p.next)if(p.roll==roll)return p;
        return null;
    }
    public boolean updateGrade(int roll,char grade) {
        Student s=search(roll); if(s==null)return false; s.grade=grade; return true;
    }
    public void display() {
        if(head==null){System.out.println("No student records.");return;}
        for(Student p=head;p!=null;p=p.next)
            System.out.printf("Roll: %d, Name: %s, Age: %d, Grade: %c%n",p.roll,p.name,p.age,p.grade);
    }
    public static void main(String[] args) {
        StudentRecordSLL list=new StudentRecordSLL();
        list.addFirst(2,"Riya",19,'A'); list.addLast(3,"Aman",20,'B');
        list.addAt(1,1,"Neha",18,'A'); list.updateGrade(3,'A');
        list.display(); list.delete(2); System.out.println("After deletion:"); list.display();
    }
}
