public class checkpallindrome{ 
public static void main(String[]args){
int a=121;
int duplicate=a;
int reverse=0;
while (a>0){
int digit=a%10;
reverse=reverse*10+digit;
a=a/10;
}
if (reverse==duplicate){
System.out.println("The given number is pallindrme");
}
else{
System.out.println("The given number is not pallindrme");
}
}
}


