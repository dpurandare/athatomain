import java.io.*;
import fileio.*;

class Seq2Index extends Object{
    DspFileObject VideoFile_FO;
    DspFileObject SeqVideoFile_FO;
    VideoFileDataItem VideoFile_DI;
    DspFieldData VideoRecord;
    DspFieldData VideoRecord_VideoCode;
    DspFieldData VideoRecord_VideoTitle;
    DspFieldData VideoRecord_VideoSupplierCode;
    SeqVideoFileDataItem SeqVideoFile_DI;
    DspFieldData SeqVideoRecord;
    DspFieldData SeqVideoRecord_EndOfFile;
    DspFieldData SeqVideoRecord_SeqVideoCode;
    DspFieldData SeqVideoRecord_SeqVideoTitle;
    DspFieldData SeqVideoRecord_SeqVideoSupplierCode;
    DspFieldData VideoStatus;

    Seq2Index(){
        VideoFile_FO = new DspFileObject("IDXVIDEO.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        SeqVideoFile_FO = new DspFileObject("SEQVIDEO.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        VideoRecord= new DspFieldData("VideoRecord", DspDataTypes.CB_NULL, 0, 0, " ");
        VideoRecord_VideoCode= new DspFieldData("VideoRecord_VideoCode", DspDataTypes.CB_FLOAT, 5, 0, "9(5)");
        VideoRecord.addchild(VideoRecord_VideoCode);
        VideoRecord_VideoTitle= new DspFieldData("VideoRecord_VideoTitle", DspDataTypes.CB_CHRPTR, 40, 0, "X(40)");
        VideoRecord.addchild(VideoRecord_VideoTitle);
        VideoRecord_VideoSupplierCode= new DspFieldData("VideoRecord_VideoSupplierCode", DspDataTypes.CB_FLOAT, 2, 0, "99");
        VideoRecord.addchild(VideoRecord_VideoSupplierCode);
        SeqVideoRecord= new DspFieldData("SeqVideoRecord", DspDataTypes.CB_NULL, 0, 0, " ");
        SeqVideoRecord_EndOfFile= new DspFieldData("SeqVideoRecord_EndOfFile", DspDataTypes.CB_SPLITERAL, 0, 0, " ");
        SeqVideoRecord.addchild(SeqVideoRecord_EndOfFile);
        SeqVideoRecord_SeqVideoCode= new DspFieldData("SeqVideoRecord_SeqVideoCode", DspDataTypes.CB_FLOAT, 5, 0, "9(5)");
        SeqVideoRecord.addchild(SeqVideoRecord_SeqVideoCode);
        SeqVideoRecord_SeqVideoTitle= new DspFieldData("SeqVideoRecord_SeqVideoTitle", DspDataTypes.CB_CHRPTR, 40, 0, "X(40)");
        SeqVideoRecord.addchild(SeqVideoRecord_SeqVideoTitle);
        SeqVideoRecord_SeqVideoSupplierCode= new DspFieldData("SeqVideoRecord_SeqVideoSupplierCode", DspDataTypes.CB_FLOAT, 2, 0, "99");
        SeqVideoRecord.addchild(SeqVideoRecord_SeqVideoSupplierCode);
        VideoStatus= new DspFieldData("VideoStatus", DspDataTypes.CB_CHRPTR, 2, 0, "X(2)");
    }

    void perform() {
        Begin();
    }
    public void Begin() {
        BufferedReader SeqVideoFilebr = SeqVideoFile_FO.getReader();
        SeqVideoFile_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_READ);
        VideoFile_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_WRITE);
        // Read statement
        int i0 = SeqVideoFile_DI.read(SeqVideoFilebr);
        if(i0 == 1) {
            // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
            // in some cases it could be safely commented.
            SeqVideoRecord_EndOfFile.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
        }
        // Perform statement
        while ( !((SeqVideoRecord == SeqVideoRecord_EndOfFile))) {
            // Write statement
            bool i = CobUtil.write(VideoFile_FO, VideoRecord, SeqVideoRecord.valueStr);
            // (XXX:802 - This is yet to be checked. if error found, report.)
            if(i == false) {
                // Display statement
                System.out.printf("%s%s\n", "VIDEO STATUS :- ", VideoStatus.valueStr);
            }
            // Read statement
            int i1 = SeqVideoFile_DI.read(SeqVideoFilebr);
            if(i1 == 1) {
                // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                // in some cases it could be safely commented.
                SeqVideoRecord_EndOfFile.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
            }
        }
        VideoFile_FO.close();
        SeqVideoFile_FO.close();
        // STOP statement
        // STOP RUN - nothing required. 
    }
}
