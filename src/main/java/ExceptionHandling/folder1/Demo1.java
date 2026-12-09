package ExceptionHandling.folder1;

public class Demo1 {

    public static void main(String[] args){
        System.out.println("Execption handiling in java");
        // exemption is an event that interupts the normal flow of execeution of program

        //try catch
        try{
            int myInt= Integer.parseInt("pants");
        }catch(Exception e){
            System.out.println("Exeption occured "+e.getMessage());
        }
        System.out.println("Program ended...");

    }
}
