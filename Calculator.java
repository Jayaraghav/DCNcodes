import java.rmi.Remote;
import java.rmi.RemoteException;

public interface Calculator extends Remote {
    // Method declarations
    public int add(int a, int b) throws RemoteException;
    public int subtract(int a, int b) throws RemoteException;
    public int multiply(int a, int b) throws RemoteException;
    public double divide(int a, int b) throws RemoteException;
}