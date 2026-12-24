public class reverse_number{
public static void main(String[]args){
int num=365;
int copy=num;
int reverse=0;
while (num>0){
int digit=num%10;
reverse=reverse*10+digit;
num=num/10;
}
System.out.println("The reverse number is:"+reverse);
}
}