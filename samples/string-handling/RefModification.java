import fileio.*;
import java.io.*;

class RefModification extends Object{
    DspFieldData xStr;
    DspFieldData xStr2;
    DspFieldData StrSize;
    DspFieldData CharCount;
    DspFieldData EndCount;
    DspFieldData yStr;
    DspFieldData CharPos;
    DspFieldData StrLength;

    RefModification(){
        xStr= new DspFieldData("xStr", DspDataTypes.CB_CHRPTR, 50, 0, "X(50)");
        xStr2= new DspFieldData("xStr2", DspDataTypes.CB_CHRPTR, 32, 0, "X(32)");
        StrSize= new DspFieldData("StrSize", DspDataTypes.CB_FLOAT, 2, 0, "99");
        CharCount= new DspFieldData("CharCount", DspDataTypes.CB_FLOAT, 2, 0, "99");
        EndCount= new DspFieldData("EndCount", DspDataTypes.CB_FLOAT, 2, 0, "99");
        yStr= new DspFieldData("yStr", DspDataTypes.CB_CHRPTR, 4, 0, "X(4)");
        CharPos= new DspFieldData("CharPos", DspDataTypes.CB_FLOAT, 2, 0, "99");
        StrLength= new DspFieldData("StrLength", DspDataTypes.CB_FLOAT, 2, 0, "99");
    }

    void perform() {
        Begin();
    }
    public void Begin() {
        // Display statement
        System.out.printf("%s%s\n", "Task1 = ", xStr((9)).valueStr);
        // Display statement
        System.out.printf("%s%s\n", "Task2 = ", xStr((1)).valueStr);
        // Move statement
        StrLength.doublevalue = 13;
        // Display statement
        System.out.printf("%s%s\n", "Task3 = ", xStr2(((((StrSize))))).valueStr);
        // Display statement
        System.out.printf("%s%s%s\n", "Task4 Before = ", xStr.valueStr, "<<<<<<");
        // Move statement
        CharCount.doublevalue = 0;
        // Inspect statement
        StringInstector strinsp0 = new StringInspector(IREVERSE(xStr));
        TallyingItem titem0 = new TallyingItem(CharCount, 3, DspConstants.SPACES);
        strinsp0.addTallyingUtem(titem0);
        // Display statement
        System.out.printf("%s%s%s\n", "Task4 After = ", xStr(((1))).valueStr, "<<<<<<<");
        // Perform statement
        for(CharCount.doublevalue = 50; !(xStr((CharCount)).valueStr != DspConstants.SPACES); CharCount.doublevalue = CharCount.doublevalue + (-1)) {
            // Display statement
            System.out.printf("%s\n", "DUMMY");
        }
        // Display statement
        System.out.printf("%s%s%s\n", "Task4 After = ", xStr((1)).valueStr, "<<<<<<<");
        // Move statement
        CharCount.doublevalue = 1;
        // Inspect statement
        StringInstector strinsp1 = new StringInspector(xStr.valueStr);
        TallyingItem titem2 = new TallyingItem(CharCount, 3, DspConstants.SPACES);
        strinsp1.addTallyingUtem(titem2);
        // Display statement
        System.out.printf("%s%s\n", "Task5 =", xStr(((CharCount))).valueStr);
        // Move statement
        CharCount.doublevalue = 1;
        // Inspect statement
        StringInstector strinsp2 = new StringInspector(xStr.valueStr);
        TallyingItem titem4 = new TallyingItem(CharCount, 1, NULL);
        titem4.addBeforeAfterItem(new BeforeAfterItem(1, "source"));
        strinsp2.addTallyingUtem(titem4);
        // Display statement
        System.out.printf("%s%s\n", "Task6 First occurrence is in char position ", CharCount.doublevalue);
        // Move statement
        yStr.valueStr = "fred";
        // Move statement
        EndCount.doublevalue = 51;
        // Perform statement
        for(CharPos.doublevalue = 1; !(CharPos.doublevalue > 4); CharPos.doublevalue = CharPos.doublevalue + 1) {
            // Move statement
            CharCount.doublevalue = 1;
            // Inspect statement
            StringInstector strinsp3 = new StringInspector(xStr.valueStr);
            TallyingItem titem6 = new TallyingItem(CharCount, 1, NULL);
            titem6.addBeforeAfterItem(new BeforeAfterItem(1, yStr((CharPos)).valueStr));
            strinsp3.addTallyingUtem(titem6);
            // If-Else statement
            if(CharCount.doublevalue < EndCount.doublevalue) {
                // Move statement
                EndCount.doublevalue = CharCount.doublevalue;
            } 
        }
        // Display statement
        System.out.printf("%s%s\n", "Task7 First occurrence is in char position ", EndCount.doublevalue);
        // Display statement
        System.out.printf("%s%s\n", "The character is ", xStr((EndCount)).valueStr);
        // STOP statement
        // STOP RUN - nothing required. 
    }
}
