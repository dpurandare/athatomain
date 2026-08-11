package fileio;

import java.io.*;

public class DspFileObject {
	
	FileReader fr = null;
	BufferedReader br = null;
	
	FileWriter fw = null;
	BufferedWriter bw = null;
	
	public enum ACCESSMODE {
		ACCESS_UNDEFINED, ACCESS_READ, ACCESS_WRITE, ACCESS_READ_WRITE
		//SEQUENTIAL, LINE_SEQUENTIAL, DIRECT, INDEXED
	}
	
	ACCESSMODE mode;
	String fileName = null;
	
	DspFileObject(String pname, ACCESSMODE pmode){
		fileName = pname;
		mode = pmode;
	}
	void setAccessMode(ACCESSMODE pmode){
		mode = pmode;
	}
	BufferedReader getReader(){
		try{
			fr = new FileReader(fileName);
			br = new BufferedReader(fr);
		} catch(FileNotFoundException ex){
			System.out.println(ex.getMessage());
		}
		return br;
	}
	BufferedWriter getWriter(){
		try{
			fw = new FileWriter(fileName);
			bw = new BufferedWriter(fw);
		} catch(IOException ex){
			System.out.println(ex.getMessage());
		}
		return bw;
	}
	void close(){
		try{
			if(mode == ACCESSMODE.ACCESS_READ){
				br.close();
				fr.close();
			} else if(mode == ACCESSMODE.ACCESS_WRITE){
				bw.close();
				fw.close();
			}
		} catch(IOException ex){
			// Do we ignore all exceptions while closing the handles? 
			System.out.println(ex.getMessage());
		}
	}
}
