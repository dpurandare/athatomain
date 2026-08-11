package fileio;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.util.Iterator;
import java.util.Vector;

public class DspFieldData {
	public String fieldName;
	public int dataType;
	public int length; // this is the length of the picture string. actually the size field should be used to indicate the size...
	public int size;	// added new and should be handled...
	public int decimal;
	public String displayFormat;
	public String valueStr;
	public int intValue;
	public double doubleValue;
	public DspFieldData parent;
	
	Vector <DspFieldData> children;

	public DspFieldData(String pname, int pdatatype, int plength, int pdecimal, String pdispformat){
		fieldName = pname;
		dataType = pdatatype;
		length = plength;
		decimal = pdecimal;
		displayFormat = pdispformat;
		parent = null;
		children = new Vector <DspFieldData>();
	}
	public void setVal(String pval){		
		switch(dataType){
			case DspDataTypes.CB_INT: {
				intValue = Integer.parseInt(pval);
				break;
			}
			case DspDataTypes.CB_FLOAT: {
				doubleValue = Double.parseDouble(pval);
				break;
			}
			default: {
				valueStr = pval;
				break;
			}
		}
		// if the children are present then the children should be assigned the information...
		int travlen = 0;
		Iterator<DspFieldData> itr = children.iterator();
		while(itr.hasNext()) {
			DspFieldData fld = itr.next();			
			fld.setVal(pval.substring(travlen, travlen+fld.length));
			travlen = travlen + fld.length;
		}		
	}
	public String getval(){
		String ret = new String();
		switch(dataType){
			case DspDataTypes.CB_INT: {
				ret = String.valueOf(intValue);
				break;
			}
			case DspDataTypes.CB_FLOAT: {
				ret = String.valueOf(doubleValue);
				break;
			}
			default:
				ret = valueStr;
				break;
		}
		return ret;
	}
	public void addchild(DspFieldData pchild){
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
			Iterator<DspFieldData> itr = children.iterator();
			while(itr.hasNext()){
				DspFieldData fld = itr.next();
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
			Iterator<DspFieldData> itr = children.iterator();
			while(itr.hasNext()){
				DspFieldData fld = itr.next();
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
			Iterator<DspFieldData> itr = children.iterator();
			while(itr.hasNext()){
				DspFieldData fld = itr.next();
				fld.dump();
			}
		} else {
			System.out.print(valueStr);
		}
	}
}

