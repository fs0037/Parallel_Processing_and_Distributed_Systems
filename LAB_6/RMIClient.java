
import java.rmi.registry.*;

public class RMIClient {

    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 5099);
            RemoteInterface obj = (RemoteInterface) registry.lookup("ourinfo");
            String m = obj.info();
            System.out.println(m);
        }
         catch (Exception e) {
            System.err.println(e);
        }
        

    }
}
