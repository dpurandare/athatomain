package com.athato.fileio;

import java.io.*;

import com.athato.util.StartOptions;

public class AthFileObject {

	FileReader fr = null;
	BufferedReader br = null;

	FileWriter fw = null;
	BufferedWriter bw = null;

	public enum ACCESSMODE {
		ACCESS_UNDEFINED, ACCESS_READ, ACCESS_WRITE, ACCESS_READ_WRITE
		// SEQUENTIAL, LINE_SEQUENTIAL, DIRECT, INDEXED
	}

	ACCESSMODE mode;
	String fileName = null;

	public AthFileObject(String pname, ACCESSMODE pmode) {
		fileName = pname;
		mode = pmode;
	}

	public void setAccessMode(ACCESSMODE pmode) {
		mode = pmode;
	}

	public BufferedReader getReader() {
		try {
			fr = new FileReader(fileName);
			br = new BufferedReader(fr);
		} catch (FileNotFoundException ex) {
			System.out.println(ex.getMessage());
		}
		return br;
	}

	public BufferedWriter getWriter() {
		try {
			fw = new FileWriter(fileName);
			bw = new BufferedWriter(fw);
		} catch (IOException ex) {
			System.out.println(ex.getMessage());
		}
		return bw;
	}

	public void close() {
		try {
			if (mode == ACCESSMODE.ACCESS_READ) {
				br.close();
				fr.close();
			} else if (mode == ACCESSMODE.ACCESS_WRITE) {
				bw.close();
				fw.close();
			}
		} catch (IOException ex) {
			// Do we ignore all exceptions while closing the handles?
			System.out.println(ex.getMessage());
		}
	}
	public void setStartOptions(StartOptions pop){
		// TBD
	}
}
