import java.util.*;
    public class taxcalc{
        public static void main (String args[]){
            Scanner sc=new Scanner(System.in);
            System.out.print("Enter annual Income: ");
            double income=sc.nextDouble();

            double baseTax=0;
            double cess;
            double totaltax;

            if(income<=300000){
                baseTax=0;
            }
            else if(income<=700000){
                baseTax=(income-300000)*0.05;
            }
            else if(income<=1200000){
                baseTax=20000+(income-700000)*0.10;
            }
            else{
                baseTax=70000+(income-1200000)*0.15;
            }

            cess=baseTax*0.04;
            totaltax=baseTax+cess;
            double netIncome=income-totaltax;

            System.out.println("Base tax: "+baseTax);
            System.out.println("Cess: "+cess);
            System.out.println("Total tax: "+totaltax);
            System.out.println("Net Income: "+netIncome);

        }
    }