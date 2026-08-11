import fileio.*;
import java.io.*;

class GetCustomerAddress extends Object{
    DspFieldData Customer_Id;
    DspFieldData Customer_Id_FILLER;
    DspFieldData Customer_Id_CustNum;
    DspFieldData Cust_Address;

    GetCustomerAddress(){
        Customer_Id= new DspFieldData("Customer_Id", DspDataTypes.CB_NULL, 0, 0, " ");
        Customer_Id_FILLER= new DspFieldData("Customer_Id_FILLER", DspDataTypes.CB_CHRPTR, 1, 0, "X");
        Customer_Id.addchild(Customer_Id_FILLER);
        Customer_Id_CustNum= new DspFieldData("Customer_Id_CustNum", DspDataTypes.CB_CHRPTR, 4, 0, "X(4)");
        Customer_Id.addchild(Customer_Id_CustNum);
        Cust_Address= new DspFieldData("Cust_Address", DspDataTypes.CB_CHRPTR, 40, 0, "X(40)");
    }

    void perform() {
        Begin();
    }
    public void Begin() {
        // Evaluate statement
        if(
            1234 == Customer_Id_CustNum.valueStr
            ) {
                // Move statement
                Cust_Address.valueStr = "13 Disk Drive, Castletroy, Limerick, IE";
            }
        else if(
            2345 == Customer_Id_CustNum.valueStr
            ) {
                // Move statement
                Cust_Address.valueStr = "13 Link Straat, Amsterdam, NL";
            }
        else if(
            3456 == Customer_Id_CustNum.valueStr
            ) {
                // Move statement
                Cust_Address.valueStr = "The Willows, Little Town, Arkansas, US";
            }
        else {
            // Display statement
            System.out.printf("%s\n", "Error in GetCustAddress");
        }
        // Exit statement
        System.exit(1); // forced exit.
    }
}
