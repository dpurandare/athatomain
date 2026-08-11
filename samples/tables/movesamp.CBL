	IDENTIFICATION DIVISION.
	PROGRAM-ID. corrdemo.
	DATA DIVISION.
	WORKING-STORAGE SECTION.
	01 X.
		05 A         VALUE 'A'       PIC X(1).
		05 G1.
		   10 G2.
			   15 B  VALUE 'B'       PIC X(1).
		05 C.
		   10 FILLER VALUE 'C'       PIC X(1).
		05 G3.
		   10 G4.
			   15 D  VALUE 'D'       PIC X(1).
		05 V1        VALUE 'E'       PIC X(1).
		05 E                         REDEFINES V1 PIC X(1).
		05 F         VALUE 'F'       PIC X(1).
		05 G         VALUE ALL 'G'.
		   10 G2                     OCCURS 4 TIMES PIC X(1).
		05 H         VALUE ALL 'H'   PIC X(4).
	01 Y.
		02 A                         PIC X(1).
		02 G1.
		   03 G2.
			   04 B                  PIC X(1).
		02 C                         PIC X(1).
		02 G3.
		   03 G5.
			   04 D                  PIC X(1).
		02 E                         PIC X(1).
		02 V2                        PIC X(1).
		02 G                         PIC X(4).
		02 H                         OCCURS 4 TIMES PIC X(1).
		66 F                         RENAMES V2.
	PROCEDURE DIVISION.
	100-Main.
		MOVE ALL '-' TO Y.
		DISPLAY ' Names: ' 'ABCDEFGGGGHHHH'.
		DISPLAY 'Before: ' Y.
		MOVE CORR X TO Y.
		DISPLAY ' After: ' Y.
		STOP RUN.
