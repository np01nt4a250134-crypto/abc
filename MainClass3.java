 public class MainClass3
{
public static void main(String args[])
{
   Employee a = new Employee();
        Employee b = new Employee();
        Employee c = new Employee();
         a.id = 1; 
         a.name = "Ram"; 
         a.salary = 30000;
         b.id = 2;
         b.name = "Sita"; 
         b.salary = 45000;
        c.id = 3; 
        c.name = "Hari"; 
        c.salary = 40000;
if (a.salary>b.salary && a.salary>c.salary) System.out.println(a.id+", "+a.name+", "+a.salary);
else if (b.salary>c.salary) System.out.println(b.id+", "+b.name+", "+b.salary);
else System.out.println(c.id+", "+c.name+", "+c.salary);
}
}