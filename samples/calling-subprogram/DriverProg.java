import fileio.*;
import java.io.*;

class DriverProg extends Object{
    DspFieldData UserNumber;
    DspFieldData PrnResult;
    DspFieldData Parameters;
    DspFieldData Parameters_Number1;
    DspFieldData Parameters_Number2;
    DspFieldData Parameters_FirstString;
    DspFieldData Parameters_SecondString;
    DspFieldData Parameters_Result;

    DriverProg(){
        UserNumber= new DspFieldData("UserNumber", DspDataTypes.CB_FLOAT, 2, 0, "99");
        PrnResult= new DspFieldData("PrnResult", DspDataTypes.CB_FLOAT, 6, 0, "9(6)");
        Parameters= new DspFieldData("Parameters", DspDataTypes.CB_NULL, 0, 0, " ");
        Parameters_Number1= new DspFieldData("Parameters_Number1", DspDataTypes.CB_FLOAT, 3, 0, "9(3)");
        Parameters.addchild(Parameters_Number1);
        Parameters_Number2= new DspFieldData("Parameters_Number2", DspDataTypes.CB_FLOAT, 3, 0, "9(3)");
        Parameters.addchild(Parameters_Number2);
        Parameters_FirstString= new DspFieldData("Parameters_FirstString", DspDataTypes.CB_CHRPTR, 19, 0, "X(19)");
        Parameters.addchild(Parameters_FirstString);
        Parameters_SecondString= new DspFieldData("Parameters_SecondString", DspDataTypes.CB_CHRPTR, 19, 0, "X(19)");
        Parameters.addchild(Parameters_SecondString);
        Parameters_Result= new DspFieldData("Parameters_Result", DspDataTypes.CB_FLOAT, 6, 0, "9(6)");
        Parameters.addchild(Parameters_Result);
    }

    void perform() {
        Begin();
        CallMultiplyNums();
        CallFickle();
        CallSteadFast();
        MakeFickleSteadfast();
    }
    public void Begin() {
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        CallMultiplyNums();
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        CallFickle();
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        CallSteadfast();
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        MakeFickleSteadfast();
        // STOP statement
        // STOP RUN - nothing required. 
    }
    public void CallMultiplyNums() {
        try {
            char [] cbuf = new char[120];
            BufferedReader consoleIn = new BufferedReader(new InputStreamReader(System.in));
            // Display statement
            System.out.printf("%s\n", "Input 2 numbers (3 digits each)  to be multiplied");
            // Display statement
            System.out.printf("%s", "First number -  ");
            // Accept statement
            consoleIn.read(cbuf, 0,Parameters_Number1.length);
            Parameters_Number1.setVal(new String(cbuf, 0, Parameters_Number1.length));
            consoleIn.readLine();
            // Display statement
            System.out.printf("%s", "Second number - ");
            // Accept statement
            consoleIn.read(cbuf, 0,Parameters_Number2.length);
            Parameters_Number2.setVal(new String(cbuf, 0, Parameters_Number2.length));
            consoleIn.readLine();
            // Display statement
            System.out.printf("%s%s\n", "The first string  is ", Parameters_FirstString.valueStr);
            // Display statement
            System.out.printf("%s%s\n", "The second string is ", Parameters_SecondString.valueStr);
            // Display statement
            System.out.printf("%s\n", ">>>>>>>>> Calling the sub-program now");
            // Call statement
            MultiplyNums prg0 = new MultiplyNums();
            CallParam p0 = new CallParam(Parameters_Number1, true);
            prg0.addParam(p0);
            CallParam p1 = new CallParam(Parameters_Number2, true);
            prg0.addParam(p1);
            CallParam p2 = new CallParam(Parameters_FirstString, true);
            prg0.addParam(p2);
            CallParam p3 = new CallParam(Parameters_SecondString, false);
            prg0.addParam(p3);
            CallParam p4 = new CallParam(Parameters_Result, false);
            prg0.addParam(p4);
            prg0.run();
            // Display statement
            System.out.printf("%s\n", "Back in the main program now <<<<<<<<<<<");
            // Move statement
            PrnResult.doubleValue = Parameters_Result.doubleValue;
            // Display statement
            System.out.printf("%s%s%s%s%s\n", Parameters_Number1.doubleValue, " multiplied by ", Parameters_Number2.doubleValue, " is = ", PrnResult.doubleValue);
            // Display statement
            System.out.printf("%s%s\n", "The first string is  ", Parameters_FirstString.valueStr);
            // Display statement
            System.out.printf("%s%s\n", "The second string is ", Parameters_SecondString.valueStr);
        } catch(IOException ex) {
            // exception handing code
            System.out.println(ex.getMessage());
        }
    }
    public void CallFickle() {
        // Display statement
        System.out.printf("%s\n", DspConstants.SPACES);
        // Display statement
        System.out.printf("%s\n", "------------------- Calling Fickle ---------");
        // Move statement
        UserNumber.doubleValue = 10;
        // Call statement
        Fickle prg1 = new Fickle();
        CallParam p5 = new CallParam(UserNumber, true);
        prg1.addParam(p5);
        prg1.run();
        // Move statement
        UserNumber.doubleValue = 10;
        // Call statement
        Fickle prg2 = new Fickle();
        CallParam p6 = new CallParam(UserNumber, true);
        prg2.addParam(p6);
        prg2.run();
        // Move statement
        UserNumber.doubleValue = 10;
        // Call statement
        Fickle prg3 = new Fickle();
        CallParam p7 = new CallParam(UserNumber, true);
        prg3.addParam(p7);
        prg3.run();
    }
    public void CallSteadFast() {
        // Display statement
        System.out.printf("%s\n", DspConstants.SPACES);
        // Display statement
        System.out.printf("%s\n", "------------------- Calling Steadfast ---------");
        // Move statement
        UserNumber.doubleValue = 10;
        // Call statement
        Steadfast prg4 = new Steadfast();
        CallParam p8 = new CallParam(UserNumber, true);
        prg4.addParam(p8);
        prg4.run();
        // Move statement
        UserNumber.doubleValue = 10;
        // Call statement
        Steadfast prg5 = new Steadfast();
        CallParam p9 = new CallParam(UserNumber, true);
        prg5.addParam(p9);
        prg5.run();
        // Move statement
        UserNumber.doubleValue = 10;
        // Call statement
        Steadfast prg6 = new Steadfast();
        CallParam p10 = new CallParam(UserNumber, true);
        prg6.addParam(p10);
        prg6.run();
    }
    public void MakeFickleSteadfast() {
        // Display statement
        System.out.printf("%s\n", DspConstants.SPACES);
        // Display statement
        System.out.printf("%s\n", "----- Making fickle act like Steadfast -------");
        // Cancel statement : (XXX: 901-NTI)
        // Move statement
        UserNumber.doubleValue = 10;
        // Call statement
        Fickle prg7 = new Fickle();
        CallParam p11 = new CallParam(UserNumber, true);
        prg7.addParam(p11);
        prg7.run();
        // Cancel statement : (XXX: 901-NTI)
        // Move statement
        UserNumber.doubleValue = 10;
        // Call statement
        Fickle prg8 = new Fickle();
        CallParam p12 = new CallParam(UserNumber, true);
        prg8.addParam(p12);
        prg8.run();
        // Cancel statement : (XXX: 901-NTI)
        // Move statement
        UserNumber.doubleValue = 10;
        // Call statement
        Fickle prg9 = new Fickle();
        CallParam p13 = new CallParam(UserNumber, true);
        prg9.addParam(p13);
        prg9.run();
    }
}
