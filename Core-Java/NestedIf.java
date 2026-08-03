class NestedIf{
public static void main (String[] args)
{
int n = 26;

if(n >= 0){
System.out.println(n+" is a positive number");
if(n%2 == 0){
System.out.println(n+" is an even number");
}
else{
System.out.println(n+" is not an even number");
}
}
else{
System.out.println(n+" is a negative number");
}
}
}