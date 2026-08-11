import fileio.*;
import java.io.*;

class GetPostage extends Object{
    DspFieldData Copy_Postage;
    DspFieldData Country_Code;

    GetPostage(){
        Copy_Postage= new DspFieldData("Copy_Postage", DspDataTypes.CB_FLOAT, 15, 2, "9");
        Country_Code= new DspFieldData("Country_Code", DspDataTypes.CB_CHRPTR, 2, 0, "XX");
    }

    void perform() {
        Begin();
    }
    public void Begin() {
        // Evaluate statement
        if(
            "IE" == Country_Code.valueStr
            ) {
                // Move statement
                Copy_Postage.doubleValue = 5.5;
            }
        else if(
            "NL" == Country_Code.valueStr
            ) {
                // Move statement
                Copy_Postage.doubleValue = 7.25;
            }
        else if(
            "US" == Country_Code.valueStr
            ) {
                // Move statement
                Copy_Postage.doubleValue = 1.5;
            }
        else {
            // Display statement
            System.out.printf("%s\n", "Error in Get-Postage");
        }
        // Exit statement
        System.exit(1); // forced exit.
    }
}
