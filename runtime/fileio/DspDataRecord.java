package fileio;

import java.util.*;
import java.io.*;

import fileio.DspFieldData;

public class DspDataRecord {	
	Vector <DspFieldData> fields;
	
	int size;
	int length;
	DspDataRecord(){
		size = 0;
		fields = new Vector <DspFieldData> ();
	}
	void addField(DspFieldData data){
		fields.add(data);
		size++;
		length = length + data.length;
	}
	DspFieldData getField(int index){
		return fields.get(index);
	}
	void remove(int index){
		DspFieldData fld = fields.get(index);
		length = length - fld.length;
		fields.remove(index);
	}
	int getLength(){
		return length;
	}
//	int read(BufferedReader pbr){
//		int ret = 0;
//		while(readRecord(pbr) != 1) { 
//			dump();
//		}
//		return ret;
//	}
////	int readRecord(BufferedReader pbr) {
//		int ret = 0;
//	    String line;
//        Iterator<DspFieldData> itr = fields.iterator();
//        try {
//        	if((line = pbr.readLine()) != null) {
//
//        	while(itr.hasNext())  {
//        		DspFieldData fld = itr.next();
//	        	fld.read(pbr);
//	        }
//        	
//        	} else {
//        		ret = 1;
//        	}
//        } catch(IOException ex) {
//        	ret = 1;
//        }
//        return ret;
//	}

//	int writeRecord(BufferedWriter pbw){
//		int ret = 0;
//        Iterator<DspFieldData> itr = fields.iterator();
//        try {
//        	while(itr.hasNext()){
//        		DspFieldData fld = itr.next();
//        		fld.write(pbw); pbw.write("|");
//        	}
//        } catch(IOException ex){
//        	ret = 1;
//        }
//    	return ret;
//	}

	int readRecord2(BufferedReader pbr) throws IOException {
		int ret = 0;
        Iterator<DspFieldData> itr = fields.iterator();
    	while(itr.hasNext())  {
    		DspFieldData fld = itr.next();
        	fld.read(pbr);
        }
        return ret;
	}
	int writeRecord2(BufferedWriter pbw) throws IOException{
		int ret = 0;
        Iterator<DspFieldData> itr = fields.iterator();
    	while(itr.hasNext()){
    		DspFieldData fld = itr.next();
    		fld.write(pbw); pbw.write("|");
    	}
    	return ret;
	}
//	Vector <DspFieldData> readRecordData(BufferedReader pbr){
//		Vector <DspFieldData> ret = null;
//		if(readRecord(pbr) == 0) {
//			ret = fields;
//		}
//		return ret;
//	}
	void dump(){
        Iterator<DspFieldData> itr = fields.iterator();
        while(itr.hasNext())  {
        	DspFieldData fld = itr.next();
        	fld.dump();
        	System.out.print("^");
        }	
    	System.out.println();
	}
}
