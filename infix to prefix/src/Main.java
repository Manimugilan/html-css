import java .util.*;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
Stack<Character> a=new Stack<>();
Scanner in=new Scanner(System.in);
String b="A+B+(C/D)%F-C";
StringBuilder str=new StringBuilder();
     for(int i=0;i<b.length();i++){
        char ch=b.charAt(i);
        if(ch>='A'&&ch<='Z'){
             str.append(ch);
        }
        else if(ch=='(')
             a.push(ch);
        else if(ch==')') {
             while(!a.isEmpty()&&a.peek()!='('){
                  str.append( a.pop());
             }
             a.pop();
        }
        else{
             while(!a.isEmpty() &&precedence(ch) <=precedence(a.peek())){
                  str.append(a.pop());
             }
             a.push(ch);
        }

     }
     while (!a.isEmpty()){
         str.append(a.pop());
     }
    System.out.println("1"+str);

}
public static int precedence(char ch){
     if(ch=='*'||ch=='/' || ch=='%') return 2;
     else if(ch=='+'||ch=='-') return 1;
     return 0;
}
