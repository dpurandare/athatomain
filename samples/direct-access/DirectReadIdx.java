import java.io.*;
import fileio.*;

class DirectReadIdx extends Object{
    DspFileObject VideoFile_FO;
    VideoFileDataItem VideoFile_DI;
    DspFieldData VideoRecord;
    DspFieldData VideoRecord_VideoCode;
    DspFieldData VideoRecord_VideoTitle;
    DspFieldData VideoRecord_SupplierCode;
    DspFieldData VideoStatus;
    DspFieldData VideoStatus_RecordFound;
    DspFieldData RequiredKey;
    DspFieldData RequiredKey_VideoCodeKey;
    DspFieldData RequiredKey_VideoTitleKey;
    DspFieldData PrnVideoRecord;
    DspFieldData PrnVideoRecord_PrnVideoCode;
    DspFieldData PrnVideoRecord_PrnVideoTitle;
    DspFieldData PrnVideoRecord_PrnSupplierCode;

    DirectReadIdx(){
        VideoFile_FO = new DspFileObject("IDXVIDEO.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        VideoRecord= new DspFieldData("VideoRecord", DspDataTypes.CB_NULL, 0, 0, " ");
        VideoRecord_VideoCode= new DspFieldData("VideoRecord_VideoCode", DspDataTypes.CB_FLOAT, 5, 0, "9(5)");
        VideoRecord.addchild(VideoRecord_VideoCode);
        VideoRecord_VideoTitle= new DspFieldData("VideoRecord_VideoTitle", DspDataTypes.CB_CHRPTR, 40, 0, "X(40)");
        VideoRecord.addchild(VideoRecord_VideoTitle);
        VideoRecord_SupplierCode= new DspFieldData("VideoRecord_SupplierCode", DspDataTypes.CB_FLOAT, 2, 0, "99");
        VideoRecord.addchild(VideoRecord_SupplierCode);
        VideoStatus= new DspFieldData("VideoStatus", DspDataTypes.CB_CHRPTR, 2, 0, "X(2)");
        VideoStatus_RecordFound= new DspFieldData("VideoStatus_RecordFound", DspDataTypes.CB_CHRPTR, 0, 0, " ");
        VideoStatus.addchild(VideoStatus_RecordFound);
        RequiredKey= new DspFieldData("RequiredKey", DspDataTypes.CB_FLOAT, 1, 0, "9");
        RequiredKey_VideoCodeKey= new DspFieldData("RequiredKey_VideoCodeKey", DspDataTypes.CB_INT, 0, 0, " ");
        RequiredKey.addchild(RequiredKey_VideoCodeKey);
        RequiredKey_VideoTitleKey= new DspFieldData("RequiredKey_VideoTitleKey", DspDataTypes.CB_INT, 0, 0, " ");
        RequiredKey.addchild(RequiredKey_VideoTitleKey);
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
            char [] cbuf = new char[120];
            BufferedReader consoleIn = new BufferedReader(new InputStreamReader(System.in));
            VideoFile_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_READ);
            // Display statement
            System.out.printf("%s", "Chose key VideoCode = 1,  VideoTitle = 2 ->  ");
            // Accept statement
            consoleIn.read(cbuf, 0,RequiredKey.length);
            RequiredKey.setVal(new String(cbuf, 0, RequiredKey.length));
            consoleIn.readLine();
            // If-Else statement
            if((RequiredKey == RequiredKey_VideoCodeKey)) {
                // Display statement
                System.out.printf("%s", "Enter Video Code (5 digits) -> ");
                // Accept statement
                consoleIn.read(cbuf, 0,VideoRecord_VideoCode.length);
                VideoRecord_VideoCode.setVal(new String(cbuf, 0, VideoRecord_VideoCode.length));
                consoleIn.readLine();
                // Read statement
                VideoFile_DI.readRandom((DspDataItem)VideoFile_DI, "VideoFile", "VideoRecord_VideoCode", 0, 0);
            } 
            // If-Else statement
            if((RequiredKey == RequiredKey_VideoTitleKey)) {
                // Display statement
                System.out.printf("%s", "Enter Video Title (40 chars) -> ");
                // Accept statement
                consoleIn.read(cbuf, 0,VideoRecord_VideoTitle.length);
                VideoRecord_VideoTitle.setVal(new String(cbuf, 0, VideoRecord_VideoTitle.length));
                consoleIn.readLine();
                // Read statement
                VideoFile_DI.readRandom((DspDataItem)VideoFile_DI, "VideoFile", "VideoRecord_VideoTitle", 0, 0);
            } 
            // If-Else statement
            if((VideoStatus == VideoStatus_RecordFound)) {
                // Move statement
                PrnVideoRecord_PrnVideoCode.doubleValue = VideoRecord_VideoCode.doubleValue;
                // Move statement
                PrnVideoRecord_PrnVideoTitle.valueStr = VideoRecord_VideoTitle.valueStr;
                // Move statement
                PrnVideoRecord_PrnSupplierCode.doubleValue = VideoRecord_SupplierCode.doubleValue;
                // Display statement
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
