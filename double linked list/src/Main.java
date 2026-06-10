//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.*;

public static class node{
    int val;
    node pre,next;
    public node(int val){
        this.val=val;
    }
}
public static node head=null;
public static Scanner in=new Scanner(System.in);
void main() {

while(true){
    int ele=in.nextInt();
    if(ele==-1) break;
    else {
        insert(ele);
    }
}
display();
re();
}
public void insert(int val){
    node newnode=new node(val);
    if(head==null) head=newnode;
    else{
        node temp=head;
        while(temp.next!=null){
            temp=temp.next;
        }
        newnode.pre=temp;
        temp.next=newnode;
    }
}
public static void delete(){

}
public static void display(){
    node temp=head;
    if(head==null) System.out.println("empty");
    else {
        while(temp!=null){
            System.out.print(temp.val+"   ");
            temp=temp.next;
        }
    }
}
public static void re(){
    node temp=head;
    if(head==null) System.out.println("empty");
    else{
        while(temp.next!=null){
            temp= temp.next;
        }

        while(temp!=null){
            System.out.print(temp.val+"   ");
            temp=temp.pre;
        }
    }
}