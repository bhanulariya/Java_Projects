package ExceptionHandling;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Hierarchy {
    public static void main(String args[])
    {
        int result = 7/0; // unchecked exception

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        // String str = br.readLine(); // Checked Exception
        
        try {
            String str = br.readLine();
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        

    }
    
}
