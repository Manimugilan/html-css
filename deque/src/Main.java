
import java.util.*;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
static class node{
    int val;
    node next;
    node(int val){this.val=val;}
}
        public static node front=null,rear=null;
        public static Scanner in=new Scanner(System.in);
        void main() {
            int a=0;
            while(a!=8){
                System.out.print("1)enqueue \n2)dequeue \n3)display \n4)peek \n5)size\n6)insert at end\n7)delete at first\n8)exist\nEnter the option:");
                a=in.nextInt();
                switch (a){
                    case 1:
                        System.out.print("enter the number:");
                        enqueue(in.nextInt());
                        break;
                    case 2:
                        dequeue();
                        break;
                    case 3:
                        print();
                        break;
                    case 4:
                        if(front==null) System.out.println("The queue is empty");
                        else System.out.println("peek of the queue is:"+front.val);
                        break;
                    case 5:
                        size();
                        break;
                    case 6:
                        System.out.print("enter the number:");
                        insert_First();
                        break;
                    case 7:
                        System.out.print("deleting the first element");
                        delete_first();
                        break;
                    case 8:
                        System.out.println("the program is existing");
                        break;
                    default:
                        System.out.println("invalid input");
                }
                System.out.println();
            }
        }
        public static void enqueue(int val){
            node newnode=new node(val);
            if(front==null)
            {
                front=newnode;
                rear=newnode;
            }
            else{
                rear.next=newnode;
                rear=newnode;
            }
        }
        public static void print(){
            if(front==null) return;
            else{
                node newnode=front;
                while(newnode!=null){
                    System.out.print(newnode.val+" ");
                    newnode=newnode.next;
                }
            }
        }
        public static void dequeue(){
            if(front==null)
                return;
            else if(front.next==null) {
                front=null;
                rear=null;
            }
            else{
                front=front.next;
            }
        }
        public static void size(){
            node temp=front;
            int count=0;
            while(temp!=null){
                count++;
                temp=temp.next;
            }
            System.out.println("the size of the node is:"+count);
        }
public static void insert_First(){
            int a=in.nextInt();
            if(front==null){
                node temp=new node(a);
                front=temp;
                rear=temp;
            }
            else{
                node temp=new node(a);
                rear.next=temp;
                rear=temp;
            }
}
        public static void  delete_first(){
            if(front ==null) System.out.println("the queue is empty");
            if(front==rear) {front=null; rear=null;}
            else{
               node temp=front;
               while(temp.next!=rear){
                  temp= temp.next;
               }
               temp.next=null;
               rear=temp;
            }
        }