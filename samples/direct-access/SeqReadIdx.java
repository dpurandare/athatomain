import java.io.*;
import fileio.*;

class SeqReadIdx extends Object{
    DspFileObject VideoFile_FO;
    VideoFileDataItem VideoFile_DI;
    DspFieldData VideoRecord;
    DspFieldData VideoRecord_EndOfFile;
    DspFieldData VideoRecord_VideoCode;
    DspFieldData VideoRecord_VideoTitle;
    DspFieldData VideoRecord_SupplierCode;
    DspFieldData VideoStatus;
    DspFieldData RequiredSequence;
    DspFieldData RequiredSequence_VideoCodeSequence;
    DspFieldData RequiredSequence_VideoTitleSequence;
    DspFieldData PrnVideoRecord;
    DspFieldData PrnVideoRecord_PrnVideoCode;
    DspFieldData PrnVideoRecord_PrnVideoTitle;
    DspFieldData PrnVideoRecord_PrnSupplierCode;

    SeqReadIdx(){
        VideoFile_FO = new DspFileObject("IDXVIDEO.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        VideoRecord= new DspFieldData("VideoRecord", DspDataTypes.CB_NULL, 0, 0, " ");
        VideoRecord_EndOfFile= new DspFieldData("VideoRecord_EndOfFile", DspDataTypes.CB_SPLITERAL, 0, 0, " ");
        VideoRecord.addchild(VideoRecord_EndOfFile);
        VideoRecord_VideoCode= new DspFieldData("VideoRecord_VideoCode", DspDataTypes.CB_FLOAT, 5, 0, "9(5)");
        VideoRecord.addchild(VideoRecord_VideoCode);
        VideoRecord_VideoTitle= new DspFieldData("VideoRecord_VideoTitle", DspDataTypes.CB_CHRPTR, 40, 0, "X(40)");
        VideoRecord.addchild(VideoRecord_VideoTitle);
        VideoRecord_SupplierCode= new DspFieldData("VideoRecord_SupplierCode", DspDataTypes.CB_FLOAT, 2, 0, "99");
        VideoRecord.addchild(VideoRecord_SupplierCode);
        VideoStatus= new DspFieldData("VideoStatus", DspDataTypes.CB_CHRPTR, 2, 0, "X(2)");
        RequiredSequence= new DspFieldData("RequiredSequence", DspDataTypes.CB_FLOAT, 1, 0, "9");
        RequiredSequence_VideoCodeSequence= new DspFieldData("RequiredSequence_VideoCodeSequence", DspDataTypes.CB_INT, 0, 0, " ");
        RequiredSequence.addchild(RequiredSequence_VideoCodeSequence);
        RequiredSequence_VideoTitleSequence= new DspFieldData("RequiredSequence_VideoTitleSequence", DspDataTypes.CB_INT, 0, 0, " ");
        RequiredSequence.addchild(RequiredSequence_VideoTitleSequence);
        PrnVideoRecord= new DspFieldData("PrnVideoRecord", DspDataTypes.CB_NULL, 0, 0, " ");
        PrnVideoRecord_PrnVideoCode= new DspFieldData("PrnVideoRecord_PrnVideoCode", DspDataTypes.CB_FLOAT, 5, 0, "9(5)");
        PrnVideoRecord.addchild(PrnVideoRecord_PrnVideoCode);
        PrnVideoRecord_PrnVideoTitle= new DspFieldData("PrnVideoRecord_PrnVideoTitle", DspDataTypes.CB_CHRPTR, 10, 0, "B");
        PrnVideoRecord.addchild(PrnVideoRecord_PrnVideoTitle);
        PrnVideoRecord_PrnSupplierCode= new DspFieldData("PrnVideoRecord_PrnSupplierCode", DspDataTypes.CB_FLOAT, 10, 0, "B");
        PrnVideoRecord.addchild(PrnVideoRecord_PrnSupplierCode);
    }

    void perform() {
        Begin();
    }
    public void Begin() {
        try {
            BufferedReader VideoFilebr = VideoFile_FO.getReader();
            char [] cbuf = new char[120];
            BufferedReader consoleIn = new BufferedReader(new InputStreamReader(System.in));
            VideoFile_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_READ);
            // Display statement
            System.out.printf("%s", "Enter key : 1=VideoCode, 2=VideoTitle ->");
            // Accept statement
            consoleIn.read(cbuf, 0,RequiredSequence.length);
            RequiredSequence.setVal(new String(cbuf, 0, RequiredSequence.length));
            consoleIn.readLine();
            // If-Else statement
            if((RequiredSequence == RequiredSequence_VideoTitleSequence)) {
                // Move statement
                VideoRecord_VideoTitle.valueStr = DspConstants.SPACES;
                // Start statement
                StartOptions startopts0 = new StartOptions();
                startopts0.type = 1;
                startopts0.op = 1;
                startopts0.keyValue = VideoRecord_VideoTitle.valueStr;
                startopts0.withsize = 1;
                startopts0.withValue = NULL;
                startopts0.isreverse = 0;
                VideoFile_FO.setStartOptions(startopts0);
            } 
            // Read statement
            int i0 = VideoFile_DI.read(VideoFilebr);
            if(i0 == 1) {
                // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                // in some cases it could be safely commented.
                VideoRecord_EndOfFile.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
            }
            // Perform statement
            while ( !((VideoRecord == VideoRecord_EndOfFile))) {
                // Move statement
                PrnVideoRecord_PrnVideoCode.doubleValue = VideoRecord_VideoCode.doubleValue;
                // Move statement
                PrnVideoRecord_PrnVideoTitle.valueStr = VideoRecord_VideoTitle.valueStr;
                // Move statement
                PrnVideoRecord_PrnSupplierCode.doubleValue = VideoRecord_SupplierCode.doubleValue;
                // Display statement
                // Read statement
                int i1 = VideoFile_DI.read(VideoFilebr);
                if(i1 == 1) {
                    // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
                    // in some cases it could be safely commented.
                    VideoRecord_EndOfFile.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
                }
            }
            VideoFile_FO.close();
            // STOP statement
            // STOP RUN - nothing required. 
        } catch(IOException ex) {
            // exception handing code
            System.out.println(ex.getMessage());
        }
    }
}
