import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class CalculatorServer {
    public static void main(String[] args) {
        try {
            // Step 1: Create the remote object
            CalculatorImpl calculator = new CalculatorImpl();
            
            // Step 2: Start RMI registry on port 1099 (default)
            LocateRegistry.createRegistry(1099);
            System.out.println("RMI Registry started on port 1099");
            
            // Step 3: Bind the remote object to registry with a name
            Naming.rebind("rmi://localhost:1099/CalculatorService", calculator);
            
            System.out.println("Calculator Server is ready...");
            System.out.println("Server is running and waiting for client requests...");
            
        } catch (Exception e) {
            System.err.println("Server exception: " + e.getMessage());
            e.printStackTrace();
        }
    }
}