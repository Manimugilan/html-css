
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or

// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.*;
static class node {
    int val;
    node next;

   public  node(int val) {
        this.val = val;
    }
}
public static node head=null;
public static Scanner in=new Scanner(System.in);
    void main() {

        int a=0;
                while(a!=7){
                    System.out.println("1)push\n2)pop\n3)display\n4)peak\n5)size\n6)Empty or not\n7)exist\n");
                    System.out.println("Enter :");
                a=in.nextInt();
                switch(a){
                    case 1: push(); break;
                    case 2: pop();break;
                    case 3: print();break;
                    case 4: peak();break;
                    case 5: size();break;
                    case 6:empty(); break;
                    case 7:
                        System.out.println("the program is exist");break;


                }
                }

    }

public static void push(){
    System.out.println("Enter the element to push in the stack:");
  if(head==null){
      head=new node(in.nextInt());
  }
       else{
        node temp=new node(in.nextInt());
        temp.next=head;
        head=temp;
  }

}
public static void print(){
        node temp=head;
        if(head==null) System.out.println("the stack is empty");
        else{
            while(temp!=null){
                System.out.println(temp.val);
                temp=temp.next;
            }
        }
}
public static void pop(){
        node a=head;
        if(head==null){
            System.out.println("the list is empty");
        }
        else
        {
            System.out.println("the element poped form the stack is:"+head.val);
            head=a.next;
        }

}
public static void peak(){
        if(head==null){
            System.out.println("the stack is under fit");
        }
        else System.out.println("the peak of the stack is:"+head.val);
}
public static void size(){
        if(head==null) System.out.println("the stack is empty");
        else{
            node temp=head;
            int count=0;
            while(temp!=null){
                count++;
                temp=temp.next;

               }
            System.out.println("the size of the stack is:"+count);
        }
}
public static void empty(){
        if(head==null) System.out.println("the stack is empty");
        else System.out.println("the stack is not empty");
}

