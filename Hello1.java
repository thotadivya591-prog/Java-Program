import java.lang.*;
class Hello1
{
public static void main(String [] args)
{
int i,sum=0;
int a[]=new int[args.length];
if (args.length>0)
{
for(i=0;i<args.length;i++)
{
a[i]=Integer.parseInt(args[i]);
sum=sum+a[i];
System.out.println(args[i]);
}
}
System.out.println(sum);
}
}
