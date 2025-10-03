import java.util.*;
class MyException extends Exception{
    public MyException(String msg){
        super(msg);
    }
}
class ProductNotFoundException extends Exception{
    public ProductNotFoundException(String msg){
        super(msg);
    }
}
class Employees{
    private HashMap<Integer, String> emp=new HashMap<>();
    public void addEmp(Integer id, String name){
        emp.put(id,name);
    }
    public void searchEmp(Integer id){
        System.out.println("ID: "+id+" Name: "+emp.get(id));
    }
    public void printEmp() throws MyException{
        if(emp.isEmpty()){
            throw new MyException("No data found");
        }
        else{
            for(Map.Entry<Integer,String> entry: emp.entrySet()){
                System.out.println("ID: "+ entry.getKey()+" Name: "+entry.getValue());
            }
        }
    }
}
class Products{
    private HashMap<String, Double> products=new HashMap<>();
    public void addProd(String id, Double name){
        products.put(id,name);
    }
    public void discount(String id,Double disc) throws ProductNotFoundException, IllegalArgumentException{
        if(disc<0 || disc>100) throw new IllegalArgumentException("Discount is invalid");
        if(!products.containsKey(id)) throw new ProductNotFoundException("Product not found");
        products.replace(id, products.get(id)*(100.0-disc)/100);
        System.out.println("ID: "+id+ " Price: "+products.get(id));
    }
}
public class LabMST {
    public static void main(String[]args) {
        Employees employees=new Employees();
        Products products=new Products();

        //question 2
        employees.addEmp(101, "John");
        employees.addEmp(102, "Jane");
        employees.addEmp(103, "Mike");
        try{
            employees.printEmp();
        }catch(MyException e){
            System.out.println(e.getMessage());
        }

        //question 4
        products.addProd("P001",50.0);
        try{
            products.discount("P001",20.0);
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        try{
            products.discount("P002",150.0);
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        try{
            products.discount("P999",20.0);
        }catch(Exception e){
            System.out.println(e.getMessage());
        }

    }
}
