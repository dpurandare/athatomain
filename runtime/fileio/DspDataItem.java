package fileio;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.util.Iterator;
import java.util.*;

public class DspDataItem {
	Vector <DspDataRecord> records;
	int inited = 0;
	int length = 0;
	
	DspDataItem(){
		records = new Vector <DspDataRecord>();
	}
	void init(){
		inited = 1;
	}
	void addRecord(DspDataRecord precord){
		records.add(precord);
		length += precord.length;
	}
	int read(BufferedReader pbr) { 
		int ret = 0;
		if(inited == 0) init();
		
		Iterator<DspDataRecord> itr = records.iterator();
		
		String line = null;
		try {			
			if((line = pbr.readLine()) != null) {		
				if(line.length() < length) {
					//ret = 1;
				} else {
					while(itr.hasNext()){
						DspDataRecord datarecord = itr.next();
						ret += datarecord.readRecord2(pbr);
					}
				}
			} else {
				ret = 1;
			}
			
        } catch(IOException ex) {
        	ret = 1;
        }
		return ret;
	}
	int write(BufferedWriter pbw){
		int ret = 0;
		if(inited == 0) init();
		Iterator<DspDataRecord> itr = records.iterator();
		try {
			while(itr.hasNext()){
				DspDataRecord datarecord = itr.next();
				ret += datarecord.writeRecord2(pbw);
			}
		} catch(IOException ex){
			ret = 1;
		}
		return ret;
	}
	void dump(){
		Iterator<DspDataRecord> itr = records.iterator();
		while(itr.hasNext()){
			DspDataRecord datarecord = itr.next();
			datarecord.dump();
		}
		System.out.println();
	}
}
