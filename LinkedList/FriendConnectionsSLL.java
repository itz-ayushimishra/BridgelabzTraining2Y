import java.util.*;
public class FriendConnectionsSLL {
    static class User {int id,age;String name;Set<Integer> friends=new LinkedHashSet<>();User next;
        User(int i,String n,int a){id=i;name=n;age=a;}}
    private User head;
    public void addUser(int id,String name,int age){if(findId(id)!=null)throw new IllegalArgumentException("Duplicate user ID.");
        User x=new User(id,name,age);if(head==null)head=x;else{User p=head;while(p.next!=null)p=p.next;p.next=x;}}
    private User findId(int id){for(User p=head;p!=null;p=p.next)if(p.id==id)return p;return null;}
    public void searchName(String name){boolean f=false;for(User p=head;p!=null;p=p.next)if(p.name.equalsIgnoreCase(name)){print(p);f=true;}if(!f)System.out.println("User not found.");}
    public void searchId(int id){User p=findId(id);if(p==null)System.out.println("User not found.");else print(p);}
    public boolean addFriend(int id1,int id2){User a=findId(id1),b=findId(id2);if(a==null||b==null||id1==id2)return false;
        a.friends.add(id2);b.friends.add(id1);return true;}
    public boolean removeFriend(int id1,int id2){User a=findId(id1),b=findId(id2);if(a==null||b==null)return false;
        a.friends.remove(id2);b.friends.remove(id1);return true;}
    public void displayFriends(int id){User u=findId(id);if(u==null){System.out.println("User not found.");return;}
        System.out.println("Friends of "+u.name+":");for(int fid:u.friends){User f=findId(fid);if(f!=null)print(f);}}
    public void mutualFriends(int id1,int id2){User a=findId(id1),b=findId(id2);if(a==null||b==null){System.out.println("User not found.");return;}
        Set<Integer> mutual=new LinkedHashSet<>(a.friends);mutual.retainAll(b.friends);
        if(mutual.isEmpty())System.out.println("No mutual friends.");else for(int id:mutual){User u=findId(id);if(u!=null)print(u);}}
    public void countFriendsForEachUser(){for(User p=head;p!=null;p=p.next)System.out.println(p.name+": "+p.friends.size()+" friends");}
    private void print(User u){System.out.printf("ID: %d, Name: %s, Age: %d%n",u.id,u.name,u.age);}
    public static void main(String[] args){FriendConnectionsSLL s=new FriendConnectionsSLL();
        s.addUser(1,"Asha",20);s.addUser(2,"Ravi",21);s.addUser(3,"Meera",19);s.addUser(4,"Kabir",22);
        s.addFriend(1,2);s.addFriend(1,3);s.addFriend(2,3);s.addFriend(2,4);
        s.displayFriends(1);System.out.println("Mutual friends of 1 and 2:");s.mutualFriends(1,2);s.countFriendsForEachUser();}
}
