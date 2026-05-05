import java.util.List;
import java.util.ArrayList;

public class Program{
    public static void main(String[] args){

        List<Employee> ls = new ArrayList<>();
        
        ls.add(new Employee(123, "Farel", 2000000));

        ls.get(0).setInvoices(new Invoice[] {
            new Invoice("buku",2,10000), new Invoice("makan",100,15000)
        });

        ls.get(0).showEmployee();
    }
}