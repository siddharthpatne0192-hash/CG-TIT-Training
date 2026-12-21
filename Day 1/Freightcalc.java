import java.util.*;
    public class Freightcalc{
        public static void main (String args[]){
            Scanner sc =new Scanner(System.in);
            System.out.print("Enter Zone: ");
            char zone=sc.next().charAt(0);
            System.out.print("Enter Weight: ");
            double weight=sc.nextDouble();
            System.out.print("Is cargo Hazardous: ");
            boolean Hazardous=sc.nextBoolean();
            System.out.print("Is priority overnight: ");
            boolean priority=sc.nextBoolean();

           double rate=0;
           double baseCharge;
           double heavyFee=0;
           double hazardFee=0;

           switch(zone){
            case 'N':
            rate=12;
            break;

            case 'S':
            rate=15;
            break;

            case 'E':
            rate=18;
            break;

            case 'W':
            rate=14;
            break;

            default: 
            System.out.println("Invalid Zone");
            return;
           } 

           baseCharge=weight*rate;
           if(weight>50){
            heavyFee=baseCharge*0.10;
           }
           if(Hazardous){
            hazardFee=500;
           }
           double subTotal;
           double total;

           subTotal=baseCharge+heavyFee+hazardFee;
           if(priority){
            total=subTotal*1.25;
           }
           else{
                total=subTotal;
           }
           System.out.println("Zone Base Charge: "+baseCharge);
           System.out.println("Heavy Fee: "+heavyFee);
           System.out.println("Hazardous Fee: "+hazardFee);
           System.out.println("SubTotal: "+subTotal);
           System.out.println("Priority: "+priority);
           System.out.println("Final Total: "+total);
    }
} 