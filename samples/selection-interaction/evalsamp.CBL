IDENTIFICATION DIVISION. 
PROGRAM-ID. evaldemo. 
ENVIRONMENT DIVISION. 
DATA DIVISION. 
WORKING-STORAGE SECTION. 
01 Account-Type PIC X(1).
  88 Interest-Bearing-Checking  VALUE 'c'.
  88 Statement-Savings			VALUE 's'.
  88 Platinum-Savings 			VALUE 'p'.
01 ADB-Char				PIC X(10).
01 Ave-Daily-Balance	PIC 9(7)V99.
01 Formatted-Amount		PIC Z(6)9.99.
01 Interest-Amount 		PIC 9(7)V99.
01 WS-DATA-ITEM1        PIC X(10) VALUE "THIS IS ".
01 WS-DATA-ITEM2        PIC X(20) VALUE "STRING FIRST".


PROCEDURE DIVISION. 
000-Main. 

PERFORM FOREVER
  DISPLAY "Enter Account Type (c,s,p,other): " WITH NO ADVANCING 
  ACCEPT Account-Type
  IF Account-Type = SPACES
    STOP RUN 
  END-IF
  DISPLAY "Enter Ave Daily Balance (nnnnnnn.nn): " WITH NO ADVANCING
  ACCEPT ADB-Char
  MOVE FUNCTION NUMVAL(ADB-Char) TO Ave-Daily-Balance 
  EVALUATE TRUE ALSO Ave-Daily-Balance
*>  EVALUATE Account-Type ALSO Ave-Daily-Balance : wrong use of Account-Type
    WHEN Interest-Bearing-Checking ALSO 0.00 THRU 999.99
      MOVE 0 TO Interest-Amount
    WHEN Interest-Bearing-Checking ALSO 1000.00 THRU 1499.99
      COMPUTE Interest-Amount ROUNDED = 0.01 * Ave-Daily-Balance 
    WHEN Interest-Bearing-Checking ALSO ANY
      COMPUTE Interest-Amount ROUNDED = 0.015 * Ave-Daily-Balance
    WHEN Statement-Savings ALSO 0.00 THRU 10000.00
      COMPUTE Interest-Amount ROUNDED = 0.015 * Ave-Daily-Balance
    WHEN Statement-Savings ALSO ANY
      COMPUTE Interest-Amount ROUNDED = 0.015 * Ave-Daily-Balance
                                    + 0.175 * (Ave-Daily-Balance - 10000)
    WHEN Platinum-Savings ALSO ANY
      COMPUTE Interest-Amount ROUNDED = 0.020 * Ave-Daily-Balance
    WHEN OTHER
      MOVE 0 TO Interest-Amount 
  END-EVALUATE
  MOVE Interest-Amount TO Formatted-Amount
  DISPLAY "Accrued Interest = " Formatted-Amount
  


    STRING   WS-DATA-ITEM1	DELIMITED BY SIZE
		WS-DATA-ITEM2	DELIMITED BY SPACES
		'  EXAMPLE.  '	DELIMITED BY SIZE
	INTO	WS-DESTINATION  
  
   UNSTRING source-string 	DELIMITED BY 	"/"     
		INTO 	destination-string1 	 
          		Destination-string2 	 
          		Destination-string3 	 
   END-UNSTRING
*   Input:  	Source-string = "19/11/2010"
*
*   Output:  Destination-string1 ->  "19"
*	    Destination-string2 ->  "11"
*	    Destination-String3 ->  "2010"	

  UNSTRING source-string DELIMITED BY 	"/"    OR      "#"    OR  ALL SPACES
           INTO  destination-string1  DELIMITER IN hold-delimiter1 COUNT IN char-counter1
                 destination-string2  DELIMITER IN hold-delimiter2 COUNT IN char-counter2
                 destination-string3  DELIMITER IN hold-delimiter3 COUNT IN char-counter3
                 destination-string4  DELIMITER IN hold-delimiter4 COUNT IN char-counter4

	   WITH POINTER 	pointer-integer
	   TALLYING IN 		destination-count
	   ON OVERFLOW  	DISPLAY "Overflow occurred"
	   NOT ON OVERFLOW  	DISPLAY "No overflow"
   END-UNSTRING

	STRING WS-DATA-ITEM1	DELIMITED BY SPACES
		SPACE 			DELIMITED BY SIZE
		WS-DATA-ITEM2	DELIMITED BY "#"
		SPACE 			DELIMITED BY SIZE
		WS-DATA-ITEM3 	DELIMITED BY SIZE
	INTO	WS-DESTINATION
	WITH POINTER WS-POINTER
	ON OVERFLOW
		DISPLAY "Overflow condition occurred"
	END-STRING
  

*  Input:  	Source-string   = "+TODAYSDATEIS      19//11-2010"
*                Pointer-integer = 02

*  Output:  Once the above statement executed destination variables hold these values.
 
*	Destination-string1 ->  "TODAYSDATEIS"
*	Destination-string2 ->  "19"
*	Destination-string3 ->  (Spaces)
*	Destination-string4 ->  "11-2010"

*	Unstring will start from position 2 in source-string because of value in 
*        WITH POINTER option.

   
     
END-PERFORM.

