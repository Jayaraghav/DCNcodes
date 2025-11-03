import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class CalculatorImpl extends UnicastRemoteObject implements Calculator {
    
    // Constructor must throw RemoteException
    public CalculatorImpl() throws RemoteException {
        super();
    }
    
    // Implementation of remote methods
    @Override
    public int add(int a, int b) throws RemoteException {
        System.out.println("Server: Adding " + a + " + " + b);
        return a + b;
    }
    
    @Override
    public int subtract(int a, int b) throws RemoteException {
        System.out.println("Server: Subtracting " + a + " - " + b);
        return a - b;
    }
    
    @Override
    public int multiply(int a, int b) throws RemoteException {
        System.out.println("Server: Multiplying " + a + " * " + b);
        return a * b;
    }
    
    @Override
    public double divide(int a, int b) throws RemoteException {
        System.out.println("Server: Dividing " + a + " / " + b);
        if (b == 0) {
            throw new RemoteException("Cannot divide by zero");
        }
        return (double) a / b;
    }
}