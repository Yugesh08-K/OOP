public class Specialnumber{
public static void main(String[]args){
int num=378;
int sam=num;
int sim=0;
while(num>0){
sim=sam+(sam%10);
num=num/10;
}
if (sim%2==0){
System.out.print("It is Special number");
}
else{
System.out.print("It is  not Special number");
}
}
}