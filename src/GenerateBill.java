import java.io.*;
import th.ac.npru.se.phongsakorn.GetPlanFactory;
import th.ac.npru.se.phongsakorn.Plan;

class GenerateBill {  
    public static void main(String args[]) throws IOException {  
        GetPlanFactory planFactory = new GetPlanFactory();  
          
        System.out.print("Enter the name of plan for which the bill will be generated: ");  
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));  

        String planName = br.readLine();  
        System.out.print("Enter the number of units for bill will be calculated: ");  
        int units = Integer.parseInt(br.readLine());  

        Plan p = planFactory.getPlan(planName);  

        // call getRate() method and calculateBill() method of the selected Plan  
        if (p != null) {
            System.out.print("Bill amount for " + planName + " of " + units + " units is: ");  
            p.getRate();  
            p.calculateBill(units);  
        } else {
            System.out.println("Invalid plan name entered.");
        }
    }  
} // end of GenerateBill class
