import fileio.*;
import java.io.*;

class Conditions extends Object{
    DspFieldData Char;
    DspFieldData Char_Vowel;
    DspFieldData Char_Consonant;
    DspFieldData Char_Digit;
    DspFieldData Char_ValidCharacter;

    Conditions(){
        Char= new DspFieldData("Char", DspDataTypes.CB_CHRPTR, 1, 0, "X");
        Char_Vowel= new DspFieldData("Char_Vowel", DspDataTypes.CB_CHRPTR, 0, 0, " ");
        Char.addchild(Char_Vowel);
        Char_Consonant= new DspFieldData("Char_Consonant", DspDataTypes.CB_CHRPTR, 0, 0, " ");
        Char.addchild(Char_Consonant);
        Char_Digit= new DspFieldData("Char_Digit", DspDataTypes.CB_CHRPTR, 0, 0, " ");
        Char.addchild(Char_Digit);
        Char_ValidCharacter= new DspFieldData("Char_ValidCharacter", DspDataTypes.CB_CHRPTR, 0, 0, " ");
        Char.addchild(Char_ValidCharacter);
    }

    void perform() {
        Begin();
    }
    public void Begin() {
        try {
            char [] cbuf = new char[120];
            BufferedReader consoleIn = new BufferedReader(new InputStreamReader(System.in));
            // Display statement
            System.out.printf("%s\n", "Enter lower case character or digit. No data ends.");
            // Accept statement
            consoleIn.read(cbuf, 0,Char.length);
            Char.setVal(new String(cbuf, 0, Char.length));
            consoleIn.readLine();
            // Perform statement
            while ( !(!(Char == Char_ValidCharacter))) {
                // Evaluate statement
                if(
                    (Char.valueStr == Char_Vowel.valueStr)
                    ) {
                        // Display statement
                        System.out.printf("%s%s%s\n", "The letter ", Char.valueStr, " is a vowel.");
                    }
                else if(
                    (Char.valueStr == Char_Consonant.valueStr)
                    ) {
                        // Display statement
                        System.out.printf("%s%s%s\n", "The letter ", Char.valueStr, " is a consonant.");
                    }
                else if(
                    (Char.valueStr == Char_Digit.valueStr)
                    ) {
                        // Display statement
                        System.out.printf("%s%s\n", Char.valueStr, " is a digit.");
                    }
                else {
                    // Display statement
                    System.out.printf("%s\n", "problems found");
                }
            }
            // STOP statement
            // STOP RUN - nothing required. 
        } catch(IOException ex) {
            // exception handing code
            System.out.println(ex.getMessage());
        }
    }
}
