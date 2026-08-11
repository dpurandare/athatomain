000100 IDENTIFICATION DIVISION.
000200 PROGRAM-ID. PHNADD02.
000300*--------------------------------------------------
000400* This program creates a new data file if necessary
000500* and adds records to the file from user entered
000600* data.
000700*--------------------------------------------------
000800 ENVIRONMENT DIVISION.
000900 INPUT-OUTPUT SECTION.
001000 FILE-CONTROL.
001100     SELECT OPTIONAL PHONE-FILE2
001200*or  SELECT PHONE-FILE
001300         ASSIGN TO "phone.dat"
001400*or      ASSIGN TO "phone"
001500         ORGANIZATION IS SEQUENTIAL.
001600
001700 DATA DIVISION.
001800 FILE SECTION.
001900 FD  PHONE-FILE2
002000     LABEL RECORDS ARE STANDARD.
002100 01  PHONE-RECORD.
002200     05  PHONE-LAST-NAME      PIC X(20).
002300     05  PHONE-FIRST-NAME     PIC X(20).
002400     05  PHONE-NUMBER         PIC X(15).
002900 01  PROMPT-1               PIC X(9) 	VALUE "Last Name".
002500
002600 WORKING-STORAGE SECTION.
002700
002800* Variables for SCREEN ENTRY
003300 01  YES-NO                 PIC X.
003400 01  ENTRY-OK               PIC X.
003500
002900 01  PROMPT-1               PIC X(9) 	VALUE "Last Name".
003000 01  PROMPT-2               PIC X(10) 	VALUE "First Name".
003100 01  PROMPT-3               PIC X(6) 	VALUE "Number".
003200
003600 PROCEDURE DIVISION.
003700 MAIN-LOGIC SECTION.
003800 PROGRAM-BEGIN.
003900
004200     PERFORM ADD-RECORDS
004300         UNTIL YES-NO = "N".
004400     PERFORM CLOSING-PROCEDURE.
004500
166200 D60-10-CHECK-FOR-SERIES-UPDATE.                                  EXEC84.2
166300     IF      WB-SEQ-1 IS NOT NUMERIC                              EXEC84.2
166400             GO TO   D60-30-CHECK-END.                            EXEC84.2
166500                                                                  EXEC84.2
166600     IF      WB-SEQ-2 IS NUMERIC                                  EXEC84.2
166700             PERFORM D62-SERIES-UPDATE                            EXEC84.2
166800             GO TO   D60-30-CHECK-END                             EXEC84.2
166900     ELSE                                                         EXEC84.2
167000             PERFORM D67-LINE-UPDATE.                             EXEC84.2
167100                                                                  EXEC84.2
004600 PROGRAM-DONE.
004700     STOP RUN.
004800
