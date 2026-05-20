import java.rmi.RemoteException;
import java.rmi.registry.*;
import java.rmi.server.UnicastRemoteObject;
public class RMIServer extends UnicastRemoteObject implements RemoteInterface {
public RMIServer ()throws RemoteException
{

}
    @Override
    public String info ()throws RemoteException
    {
             return "Hello Client you are connected";
    }
    public static void main(String[] args) {
        try {
             RMIServer serverRMI=new RMIServer();
             Registry registry=LocateRegistry.createRegistry(5099);
             registry.bind("ourinfo",serverRMI);
             System.err.println("Server Starting....");

            
        } 
        catch (Exception e) {
            System.err.println(e);
        }
       
        
        


    }
}
