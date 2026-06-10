//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.*;;
static class node{
    int val;
    node next;
    node(int val){
        this .val=val;
    }
}
public static node head=null;
void main() {
    Scanner in=new Scanner(System.in);
    System.out.println("1)creation\n2)insert first\n3)insert the data at the posistion\n4)insert last\n5)delete first \n6)delete last\n7)delete with position\n8)search\n9)delete by element\n10)exist");
    int n=in.nextInt();

    while(n!=10){

        switch(n){
            case 1:
            create();
            print(head);
            break;
            case 2:
                    System.out.println("Enter an element for insert at first");
                    insertFirst(in.nextInt());
                    print(head);
                    break;
            case 3:
                System.out.println("entert the posistion number and element:");
                insertPosistin(in.nextInt(),in.nextInt());
                print(head);
                break;

            case 4:
                    System.out.println("Enter an element for insert at last");
                    insertLast(in.nextInt());
                    print(head);
        break;
            case 5:
                System.out.println("Deleteing the first element");
                delfirst();
                print(head);
                break;
            case 6:
                System.out.println("Deleteing the last element");
                deletlast();
                print(head);
                break;
            case 7:
                System.out.println("Delete the n element\n Enter the position:");
                deletpos(in.nextInt());
                print(head);
                break;
            case 8:
                System.out.println("Enter the searching element:");
                search(in.nextInt());
                break;
            case 9:
                System.out.println("Enter the  element to delete:");
                deleteByElement(in.nextInt());
                print(head);
                break;
            case 10:
                System.out.println("the program is exist");
                break;

            default:
                System.out.println("invalid input");
        }
        System.out.println("1)creation\n2)insert first\n3)insert the data at the position \n4)insert last\n5)delete first \n6)delete last\n7)delete with position\n8)search\n9)delete by element\n10)exist");
        n=in.nextInt();}
}
public static void insertPosistin(int n,int data){
    node a=head;
    if(a==null ){
        if(n==1)
        a=new node(data);
        else System.out.println("no position");
    }
    else{
        int i=0;
        while(a!=null){
            a=a.next;
            i++;
            if(i==n-2){
                break;
            }
        }
        if(i==n-2){
            node temp=new node(data);
            temp.next=a.next;
            a.next=temp;
        }
        else System.out.println("invalide posistion");
    }

}
public static void insertLast(int a){
    node b=head;
    if(head==null){
        head=new node(a);
    }
    while(b.next!=null){
        b=b.next;
    }
    node temp=new node(a);
    b.next=temp;

}
public static void insertFirst(int n){
    node temp=new node(n);
    if(head==null){
        head=temp;
    }
    else{
    temp.next=head;
    head=temp;}

}
public static void create(){

    Scanner in=new Scanner(System.in);
    System.out.println("enter the size of list:");
    int n=in.nextInt();
     head=new node(in.nextInt());
    node temp=head;
     for (int i=0;i<n-1;i++){
          node a=new node(in.nextInt());
          temp.next=a;
          temp=a;
     }

}
public static void print(node head){
    node temp=head;
    if(temp==null)
        System.out.println("null");
    while(temp!=null){
        System.out.print(temp.val+"  ");
        temp=temp.next;
    }

}
public static void delfirst(){
    node temp=head;
    head=temp.next;
}
public static void deletlast(){
    node temp=head;
    while(temp.next.next!=null){
        temp=temp.next;
    }
    temp.next=null;
}
public static void deletpos(int n){
    node a=head;
    if(head==null){
        System.out.println("the list is emty");
    }
    else{
        for(int i=0;i<n-2;i++){
            if(a!=null){
                a=a.next;
            }
            else System.out.println("invalid posistion");
        }
       if(a!=null ){
           if(a.next!=null){
           if(a.next.next!=null){
               a.next=a.next.next;
           }
           else a.next=null;
       }
    }
}}
public static void search(int b){
    node a=head;
    int count=0;
    while(a!=null){
        if(a.val==b){
            count=1;
            break;
        }
        a=a.next;
    }
    if(count==1){
        System.out.println("the element present in the list");
    }
    else System.out.println("The element is not present in the list");
}
public static void deleteByElement(int b){

    int count=0;
    if(head==null){
        System.out.println("the list is empty");
    }
while(head!=null && head.val==b){
    head=head.next;
}
    node a=head;
        while(a!=null &&a.next!=null){
            if(a.val==b&& a.next.next!=null){
                a.next=a.next.next;
                count=1;
            }
            a=a.next;
        }

         if(a.next.val==b){
             a.next=null;
             count=1;
         }



        if(count==0) System.out.println("The element is not present in the list");

}
