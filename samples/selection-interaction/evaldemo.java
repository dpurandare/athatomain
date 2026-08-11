package fileio;

class evaldemo extends Object{

    public static void main(String [] arg) {
        000_Main();
    }
    public void 000_Main() {
        try {
                char [] cbuf = new char[120];
                BufferedReader consoleIn = new BufferedReader(new InputStreamReader(System.in));
            // Perform statement
            while(1) {
                // Display statement
                System.out.println("%s", "Enter Account Type (c,s,p,other): ");
                // Accept statement
                consoleIn.read(cbuf, 0,Account_Type.length());
                Account_Type.valueStr = new String(cbuf);
                // If-Else statement
                if(Account_Type == SPACES) {
                    // STOP statement
                    // STOP RUN - nothing required. 
                } 
                // Display statement
                System.out.println("%s", "Enter Ave Daily Balance (nnnnnnn.nn): ");
                // Accept statement
                consoleIn.read(cbuf, 0,ADB_Char.length());
                ADB_Char.valueStr = new String(cbuf);
                // Move statement
                Ave_Daily_Balance = NUMVAL(ADB_Char);
                // Evaluate statement
                if(
                    (Account_Type == Interest_Bearing_Checking)
                     && (( Ave_Daily_Balance >= 0) && ( Ave_Daily_Balance <= 999.99))
                    ) {
                        // Move statement
                        Interest_Amount = 0;
                }
                else if(
                    (Account_Type == Interest_Bearing_Checking)
                     && (( Ave_Daily_Balance >= 1000) && ( Ave_Daily_Balance <= 1499.99))
                    ) {
                        // Compute statement
                        Interest_Amount = 0.01 * Ave_Daily_Balance;
                }
                else if(
                    (Account_Type == Interest_Bearing_Checking)
                     &&  TRUE /* ANY : (XXX: 119-YTI): may be ignored */
                    ) {
                        // Compute statement
                        Interest_Amount = 0.015 * Ave_Daily_Balance;
                }
                else if(
                    (Account_Type == Statement_Savings)
                     && (( Ave_Daily_Balance >= 0) && ( Ave_Daily_Balance <= 10000))
                    ) {
                        // Compute statement
                        Interest_Amount = 0.015 * Ave_Daily_Balance;
                }
                else if(
                    (Account_Type == Statement_Savings)
                     &&  TRUE /* ANY : (XXX: 119-YTI): may be ignored */
                    ) {
                        // Compute statement
                        Interest_Amount = 0.015 * Ave_Daily_Balance + 0.175 * (Ave_Daily_Balance - 10000);
                }
                else if(
                    (Account_Type == Platinum_Savings)
                     &&  TRUE /* ANY : (XXX: 119-YTI): may be ignored */
                    ) {
                        // Compute statement
                        Interest_Amount = 0.02 * Ave_Daily_Balance;
                }
                else {
                    // Move statement
                    Interest_Amount = 0;
                }
                // Move statement
                Formatted_Amount = Interest_Amount;
                // Display statement
                System.out.println("%s%s", "Accrued Interest = ", Formatted_Amount);
                // STRING statement. 
                WS_DESTINATION = CobUtil.appendString(WS_DESTINATION, WS_DATA_ITEM1, null, null);
                WS_DESTINATION = CobUtil.appendString(WS_DESTINATION, WS_DATA_ITEM2, SPACES, null);
                WS_DESTINATION = CobUtil.appendString(WS_DESTINATION, "  EXAMPLE.  ", null, null);
                // UNSTRING statement. 
                java.util.Vector <Object> fields0 == new java.util.Vector <Object>();
                fields0.add(destination_string1);
                fields0.add(Destination_string2);
                fields0.add(Destination_string3);
                java.util.Vector<String> delims0 = new java.util.Vector<String>();
                delims0.add(new String("/"));
                CobUtil.unString(source_string, fields0, delims0, null);
                // UNSTRING statement. 
                java.util.Vector <Object> fields1 == new java.util.Vector <Object>();
                fields1.add(destination_string1);
                fields1.add(destination_string2);
                fields1.add(destination_string3);
                fields1.add(destination_string4);
                java.util.Vector<String> delims1 = new java.util.Vector<String>();
                delims1.add(new String("/"));
                delims1.add(new String("#"));
                delims1.add(new String(SPACES));
                CobUtil.unString(source_string, fields1, delims1, pointer_integer.intval());
                // STRING statement. 
                WS_DESTINATION = CobUtil.appendString(WS_DESTINATION, WS_DATA_ITEM1, SPACES, WS_POINTER);
                WS_DESTINATION = CobUtil.appendString(WS_DESTINATION, SPACES, null, WS_POINTER);
                WS_DESTINATION = CobUtil.appendString(WS_DESTINATION, WS_DATA_ITEM2, "#", WS_POINTER);
                WS_DESTINATION = CobUtil.appendString(WS_DESTINATION, SPACES, null, WS_POINTER);
                WS_DESTINATION = CobUtil.appendString(WS_DESTINATION, WS_DATA_ITEM3, null, WS_POINTER);
            }

        } catch(IOException ex) {
            // exception handing code
            System.out.println(ex.getMessage());
        }
    }
}
