package com.athato.fileio;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.util.Iterator;
import java.util.Vector;

import com.athato.util.AthConstants;

public class AthFieldData {
	public String fieldName;
	public int dataType;
	public int length; // this is the length of the picture string. actually the size field should be used to indicate the size...
	public int size;	// added new and should be handled...
	public int decimal;
	public String displayFormat;
	public String valueStr;
	public int intValue;
	public double doubleValue;
	public boolean boolvalue;
	
	public boolean specialFlag;
	
	public AthFieldData redefTarget;
	
	public int inputerror;
	// Oct 27.
	public int occurs;
	public int occursTo;
	public AthFieldData dependOn;
	public void setOccurs(int pocu, int pocuto, AthFieldData pdepend){
		occurs = pocu;
		occursTo = pocuto;
		dependOn = pdepend;
		// TBD - simplify it later. As we will handle the array through the list the size computations 
		// really won't matter, if the size is needed for some other reason then it becomes essential 
		// to maintain the value and do the size computations, else this is not required. 
		// The simplified version should have only one index specifying the total size. 
	}
	
	// Oct 27
	public int fldType; // this value will be from AthConstants
	public void setFieldType(int ptype){
		fldType = ptype;
	}
	
	public AthFieldData parent;
	Vector <AthFieldData> children;

	public AthFieldData(String pname, int pdatatype, int plength, int pdecimal, String pdispformat){
		fieldName = pname;
		dataType = pdatatype;
		length = plength;
		decimal = pdecimal;
		displayFormat = pdispformat;
		parent = null;
		children = new Vector <AthFieldData>();
		occurs = 0;
		occursTo = 0;
		inputerror = 0;
	}
	// copy the data from the corresponding structure
	public int copy(AthFieldData pval){
		// TBD
		return 0;
	}
	// assigning the string value to the entire field hierarchy
	public int copy(String pval){
		// TBD
		return 0;
	}
	// assign the special valye to the entire field hierarchy
	public int copy(int pval){
		// TBD
		return 0;
	}
	// Did not exist in the library as received - proc/CobStmtMove.cpp emits
	// "<field>.fill(<value>)" for MOVE ... TO ... ALL. Overloads mirror the
	// copy() family above since the generator's gen_value() can produce either
	// shape depending on the source operand; bodies are stubs like copy() -
	// see tasklist.md section 1.3 for the semantics still to implement
	// (repeat pval across the field's full length, honoring group/child
	// hierarchy the same way setVal()/copy() do).
	public int fill(AthFieldData pval){
		// TBD
		return 0;
	}
	public int fill(String pval){
		// TBD
		return 0;
	}
	public int fill(int pval){
		// TBD
		return 0;
	}
	// set value in case of special values
	public void setVal(int pval, boolean pSpFlag) {
		if(pSpFlag == false) {
			valueStr = String.valueOf(pval);
			intValue = pval;
			specialFlag = pSpFlag;
			return;
		}
		
		specialFlag = pSpFlag; 	// true for that matter.
		intValue =  pval;		// just in case. Remember to check if this is special value though. 
		
		switch(pval){
		case AthConstants.CB_SL_SPACES     :
			String str = " ";
			valueStr = new String(str.toCharArray(), 0, length);
			break;
		case AthConstants.CB_SL_ZERO       :
			str = "0";
			//valueStr = new String(str.toCharArray(), 0, length);
			StringBuilder sb = new StringBuilder(str);
			sb.setLength(length);
			valueStr = sb.toString();
			intValue = 0; doubleValue = 0;
			break;
		case AthConstants.CB_SL_QUOTES     :
			str = "\"";
			//valueStr = new String(str.toCharArray(), 0, length);
			sb = new StringBuilder(str);
			sb.setLength(length);
			valueStr = sb.toString();
			break;
		case AthConstants.CB_SL_HIGHVALUES :
			str = "1";
			//valueStr = new String(str.toCharArray(), 0, length);
			sb = new StringBuilder(str);
			sb.setLength(length);
			valueStr = sb.toString();
			// TBD. do the necessary translation when needed. 
			break;
		case AthConstants.CB_SL_LOWVALUES  :
			str = "0";
			//valueStr = new String(str.toCharArray(), 0, length);
			sb = new StringBuilder(str);
			sb.setLength(length);
			valueStr = sb.toString();
			// TBD. do the necessary translation when needed. 
			break;
		case AthConstants.CB_SL_NULL       :
			valueStr = "NULL";
			break;
		case AthConstants.CB_SL_TRUE       : 
			valueStr = "true";
			boolvalue = true;
			break;
		case AthConstants.CB_SL_FALSE      :
			valueStr = "false";
			boolvalue = false;
			break;
		case AthConstants.CB_SL_RECORDS    :
			break;
		case AthConstants.CB_SL_CHARACTERS :
			break;
		}
	}
	public void setVal(double pval){
		doubleValue = pval;
		intValue = (int)pval;
	}
	
	public void setVal(int pval) {
		intValue = pval;
		doubleValue = (double) pval;
	}
	
	public int compareGroup(String pval){
		// TBD. In case the field is not primitive if it is compared with some value
		// the comparison should happen with the string at the group level. In case the data is complex, 
		// this need to be checked manually. 
		return valueStr.compareTo(pval); 
	}
	
	public boolean compareGroup(int pval){
		// This is when the special literals are compared such as SPACE, QUOTE, and others.
		boolean ret;
		// TBD
		ret = false;
		return ret;
	}
	
	public int compareTo(String pval){
		// TBD
		return 0;
	}
	
	public int compareTo(AthFieldData pfld){
		// TBD
		return 0;
	}
	
	public int compareTo(int pval){
		// TBD
		return 0;
	}
	
	public boolean compareTo(boolean plav){
		// TBD
		return true;
	}
	
	public boolean compareSpecial(int pSpVal){
		boolean ret = false;
		// TBD special value comparison.
		if(specialFlag == true){
			if(pSpVal == intValue) ret = true;
		} else {
			// will need some more processing.
		}
		return ret;
	}
	
	public void setVal(String pvalx){
		String pval = pvalx.replace('\n','\0');
		int tlen = pval.length();
//		if(pval.length() < length) 
		inputerror = 1;
		try{
			valueStr = pval;
			switch(dataType){
				case AthDataTypes.CB_INT: {
					intValue = Integer.parseInt(pval, 10);
					doubleValue = Float.parseFloat(pval);
					break;
				}
				case AthDataTypes.CB_FLOAT: {
					doubleValue = Double.parseDouble(pval);
					intValue = Integer.parseInt(pval, 10);
					break;
				}
				default: {
					break;
				}
			}
			// if the children are present then the children should be assigned the information...
			int travlen = 0;
			Iterator<AthFieldData> itr = children.iterator();
			while(itr.hasNext()) {
				AthFieldData fld = itr.next();			
				fld.setVal(pval.substring(travlen, travlen+fld.length));
				travlen = travlen + fld.length;
			}
			inputerror = 0;
		} catch(Exception ex){
			// There was an error in assigning the input.
			System.out.printf("Possible error in assigning the value : %s\n", pval);
			return;
		}
		return;
	}
	
	public void setRedefine(AthFieldData pfld) {
		// Assign the redefine and handle the value operation. 
		// There could be requirement of callback so that whenever the value of the redefined field 
		// changes the change is reflected in this field.
		redefTarget = pfld;
		// TBD
	}
	
	public String getval(){
		String ret = new String();
		switch(dataType){
			case AthDataTypes.CB_INT: {
				ret = String.valueOf(intValue);
				break;
			}
			case AthDataTypes.CB_FLOAT: {
				ret = String.valueOf(doubleValue);
				break;
			}
			case AthDataTypes.CB_CHRPTR: {
				ret = valueStr;
			}
			default:
				ret = valueStr;
				break;
		}
		return ret;
	}
	public void addchild(AthFieldData pchild){
		children.add(pchild);
		// when there are children, the length is total of their lengths
		//length += pchild.length;
		pchild.parent = this;
		if(parent != null) {
			accumulate_length(pchild.length);
		} else {
			length += pchild.length;
		}
	}

	public void accumulate_length(int plength){
		length += plength;
		if(parent != null) parent.accumulate_length(plength);
	}
	
	public void read(BufferedReader pbr) throws IOException{
		if(! children.isEmpty()) {
			// read data for all children...
			Iterator<AthFieldData> itr = children.iterator();
			while(itr.hasNext()){
				AthFieldData fld = itr.next();
				fld.read(pbr);
			}
		} else {
			// individual item
			char cbuf[] = new char[80];
			pbr.read(cbuf, 0, length);
			valueStr = String.valueOf(cbuf);
		}
	}

	public void write(BufferedWriter pbw) throws IOException{
		if(! children.isEmpty()) {
			// write data for all children...
			Iterator<AthFieldData> itr = children.iterator();
			while(itr.hasNext()){
				AthFieldData fld = itr.next();
				fld.write(pbw);
			}
		} else {
			char cbuf[] = new char[20];
			cbuf = valueStr.toCharArray();
			pbw.write(cbuf);
		}
	}

	public void dump(){
		if(! children.isEmpty()) {
			// write data for all children...
			Iterator<AthFieldData> itr = children.iterator();
			while(itr.hasNext()){
				AthFieldData fld = itr.next();
				fld.dump();
			}
		} else {
			System.out.print(valueStr);
		}
	}
}

/*
01 SALARY-VALUES.
05 FILLER PIC X(25) VALUE '2600027000280002900030000'
05 FILLER PIC X(25) VALUE '2700028000290003000031000'
05 FILLER PIC X(25) VALUE '2800029000300003100032000'
05 FILLER PIC X(25) VALUE '3000032000340003600038000'
05 FILLER PIC X(25) VALUE '3200034000360003800040000'
05 FILLER PIC X(25) VALUE '3400036000380004000042000'
05 FILLER PIC X(25) VALUE '3600039000420004500048000'
05 FILLER PIC X(25) VALUE '3900042000450004800051000'
05 FILLER PIC X(25) VALUE '4200045000480005100054000'
05 FILLER PIC X(25) VALUE '4600050000540005800062000'
01 SALARY-TABLE REDEFINES SALARY-VALUES.
	05 RESPONSIBILITY OCCURS 10 TIMES.
		10 EXPERIENCE OCCURS 5 TIMES.
			15 SALARY 					PIC 9(5).

SALARY(6, 5) - valid
SALARY(5, 6) - valid however will fail
SALARY-TABLE - all 50 items
RESPONSIBILITY(1) - first row of the set with 5 values
EXPERIENCE(6, 5) - same as SALARY(6, 5)


// 1.....
//declarations
DspField Salary_Values;
DspField filler_1;
DspField filler_2;
...

//initializations... add one more parameter - fieldtype : 1 primitive, 2 group simple, 3 group with occur, 4 redefine  
Salary_Values = new DspField(...);
filler_1 = new DspField(...);
filler_2 = new DspField(...);
...

//set the values
filler_1.setValue(VAL_SINGLE, '26.......');
filler_2.setValue(VAL_SINGLE, '27.......');
...

//set the tree hierarchy
Salary_Values.addChild(filler_1);
Salary_Values.addChild(filler_2);
...

// 2......
//declarations
DspField Salary_table;
DspField Responsibility; 	// occurs - 10 times
DspField Experience;		// occurs - 5 times
DspField Salary;			// child - primitive 

//initializations...
Salary_table = new DspField(...);
Responsibility = new DspField(...); 	
Experience = new DspField(...);		
Salary = new DspField(...);			
Salary_table.setRedefine(Salary_values);
Responsibility.setOccur(10);
Experience.setOccur(5);
Salary_table.addChild(Responsibility); 
Responsibility.addChild(Experience);
Experience.addChild(Salary);

setOccur should come before the setVal. When the occurs flag is set the value setting logic
should be checked properly. 

OCCURS  x TIMES
OCCURS x TO y TIMES 
OCCURS x TO y TIMES DEPENDING on fldz
OCCURS x TO y TIMES DEPENDING on fldz ASCENDING KEY IS z1 z2
OCCURS x TO y TIMES DEPENDING on fldz ASCENDING KEY IS z1 z2 INDEXED BY w1 w2
(Only first three will be handled now) rest in version 2

*/

/*
What are High-Values and Low-Values?
Problem:

What are High-Values and Low-Values?

Resolution:

COBOL programmers sometimes use the figurative constants HIGH-VALUES and LOW-VALUES as if these constants 
will have a numeric meaning when moved to or compared with a numeric data item.Unfortunately, this intuitive 
understanding conflicts with the definition given by COBOL. Worse yet, COBOL explicitly allows the combination 
of alphanumeric and numeric data in MOVE statements and relation conditions. Therefore, past RM/COBOL compilers 
have not diagnosed programming problems that may result. Modern versions of the RM/COBOL compiler will warn you 
when HIGH-VALUES or LOW-VALUES are moved to a numeric data item and the result is not well defined. The following 
paragraphs help clarify the actual meaning of HIGH-VALUES and LOW-VALUES.

HIGH-VALUES and LOW-VALUES are defined in COBOL as always being alphanumeric. This contrasts with the figurative 
constant ZEROES, which is numeric when associated with a numeric data item and alphanumeric when associated with 
a nonnumeric data item. Despite being figurative "constants", HIGH-VALUES and LOW-VALUES may have different values 
in different programs.

LOW-VALUES is defined as one or more of the characters with the lowest position in the program collating sequence. 
HIGH-VALUES is defined as one or more of the characters with the highest position in the program collating sequence. 
The program collating sequence may be specified by the PROGRAM COLLATING SEQUENCE clause in the OBJECT-COMPUTER 
paragraph using an alphabet-name defined in the SPECIAL-NAMES paragraph. For the default native collating sequence, 
LOW-VALUES has the value X"00" (a character code of all binary zeros) and HIGH-VALUES has the value X"FF" (a character 
code of all binary ones).

LOW-VALUES and HIGH-VALUES are extremely useful when sorting alphanumeric data according to the program collating 
sequence. The RM/COBOL compiler listing allocation map shows the values assigned to LOW-VALUES and HIGH-VALUES 
whenever any special-names are defined. If the program collating sequence is declared to be PCS where PCS is defined as:

ALPHABET PCS IS "0", 1 THRU 48, 59 THRU 256, "1" THRU "9"

then LOW-VALUES will be "0" and HIGH-VALUES will be "9" for that program. In this case, MOVE LOW-VALUES or MOVE 
HIGH-VALUES to a numeric data item is well defined in COBOL.

COBOL defines that an alphanumeric to numeric MOVE occurs "as if the sending operand were described as an unsigned 
numeric integer." Thus, MOVE "123" TO NUMERIC-ITEM is equivalent to MOVE 123 TO NUMERIC-ITEM and both moves are well 
defined in COBOL. However, moving LOW-VALUES (or HIGH-VALUES) TO NUMERIC-ITEM has undefined results when the program 
collating sequence is native or is any other collating sequence where HIGH-VALUES or LOW-VALUES do not correspond 
to a native digit character.

The result is undefined because COBOL does not specify the algorithm to convert a string of characters to a numeric 
value. For any one algorithm, the results are consistent even when the string does not contain digits. However, 
different algorithms used in different implementations of COBOL often yield different results for characters that are not digits.

COBOL attempts to define a language that is highly portable from one implementation to another, without limiting 
implementations by specifying algorithms, particularly with regard to incompatible data. It is unfortunate that 
COBOL does not define a numeric figurative constant for the lowest and highest numeric value.

For an unsigned integer data item, ZERO and ALL "9", respectively, are correct. However, for signed and noninteger 
data items, COBOL provides no generic low or high value constant (clearly, this "constant" would have different 
values depending on the numeric data item with which it was associated).

Relation conditions that specify the figurative constants LOW-VALUES or HIGH-VALUES suffer from a slightly different 
problem. Such relation conditions are defined in COBOL as if the numeric operand were moved to an alphanumeric data 
item and then this alphanumeric data item compared with the nonnumeric operand, LOW-VALUES or HIGH-VALUES, according 
to the collating sequence defined for the program.

If the numeric operand contains valid data, then moving it to an alphanumeric data item will result in a string of 
native digit characters. Any sign for the numeric data item is ignored and not moved. If the program uses the native 
collating sequence, then this intermediate alphanumeric item will always compare higher than LOW-VALUES and lower than HIGH-VALUES.

*/