import java.io.*;
import fileio.*;

class SFbyMail extends Object{
    DspFileObject BookStockFile_FO;
    DspFileObject ProcessedOrdersFile_FO;
    DspFileObject OrdersFile_FO;
    BookStockFileDataItem BookStockFile_DI;
    DspFieldData BookStockRec;
    DspFieldData BookStockRec_Book_Id_BSF;
    DspFieldData BookStockRec_Book_Title_BSF;
    DspFieldData BookStockRec_Author_Id_BSF;
    DspFieldData BookStockRec_Qty_In_Stock_BSF;
    DspFieldData BookStockRec_Copy_Price_BSF;
    ProcessedOrdersFileDataItem ProcessedOrdersFile_DI;
    DspFieldData ProcessedOrdersRec;
    DspFieldData ProcessedOrdersRec_Order_Number_POF;
    DspFieldData ProcessedOrdersRec_Customer_Id_POF;
    DspFieldData ProcessedOrdersRec_Book_Title_POF;
    DspFieldData ProcessedOrdersRec_Qty_Required_POF;
    DspFieldData ProcessedOrdersRec_Title_Cost_POF;
    DspFieldData ProcessedOrdersRec_Title_Postage_POF;
    OrdersFileDataItem OrdersFile_DI;
    DspFieldData OrdersRec;
    DspFieldData OrdersRec_EndOfOrders;
    DspFieldData OrdersRec_Order_Number;
    DspFieldData OrdersRec_Customer_Id;
    DspFieldData OrdersRec_Book_Details;
    DspFieldData OrdersRec_Book_Details_Book_Id;
    DspFieldData OrdersRec_Book_Details_Qty_Required;
    DspFieldData BookStatus;
    DspFieldData BookNum;
    DspFieldData Copy_Postage;
    DspFieldData Cust_Address;
    DspFieldData UnstringPtr;
    DspFieldData UnstringPtr_EndOfAddress;
    DspFieldData Country_Code;

    SFbyMail(){
        BookStockFile_FO = new DspFileObject("BookStock.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        ProcessedOrdersFile_FO = new DspFileObject("ProcessedOrders.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        OrdersFile_FO = new DspFileObject("Orders.DAT", DspFileObject.ACCESSMODE.ACCESS_UNDEFINED);
        BookStockRec= new DspFieldData("BookStockRec", DspDataTypes.CB_NULL, 0, 0, " ");
        BookStockRec_Book_Id_BSF= new DspFieldData("BookStockRec_Book_Id_BSF", DspDataTypes.CB_CHRPTR, 5, 0, "X(5)");
        BookStockRec.addchild(BookStockRec_Book_Id_BSF);
        BookStockRec_Book_Title_BSF= new DspFieldData("BookStockRec_Book_Title_BSF", DspDataTypes.CB_CHRPTR, 30, 0, "X(30)");
        BookStockRec.addchild(BookStockRec_Book_Title_BSF);
        BookStockRec_Author_Id_BSF= new DspFieldData("BookStockRec_Author_Id_BSF", DspDataTypes.CB_FLOAT, 4, 0, "9(4)");
        BookStockRec.addchild(BookStockRec_Author_Id_BSF);
        BookStockRec_Qty_In_Stock_BSF= new DspFieldData("BookStockRec_Qty_In_Stock_BSF", DspDataTypes.CB_FLOAT, 3, 0, "999");
        BookStockRec.addchild(BookStockRec_Qty_In_Stock_BSF);
        BookStockRec_Copy_Price_BSF= new DspFieldData("BookStockRec_Copy_Price_BSF", DspDataTypes.CB_FLOAT, 15, 2, "9");
        BookStockRec.addchild(BookStockRec_Copy_Price_BSF);
        ProcessedOrdersRec= new DspFieldData("ProcessedOrdersRec", DspDataTypes.CB_NULL, 0, 0, " ");
        ProcessedOrdersRec_Order_Number_POF= new DspFieldData("ProcessedOrdersRec_Order_Number_POF", DspDataTypes.CB_CHRPTR, 7, 0, "X(7)");
        ProcessedOrdersRec.addchild(ProcessedOrdersRec_Order_Number_POF);
        ProcessedOrdersRec_Customer_Id_POF= new DspFieldData("ProcessedOrdersRec_Customer_Id_POF", DspDataTypes.CB_CHRPTR, 5, 0, "X(5)");
        ProcessedOrdersRec.addchild(ProcessedOrdersRec_Customer_Id_POF);
        ProcessedOrdersRec_Book_Title_POF= new DspFieldData("ProcessedOrdersRec_Book_Title_POF", DspDataTypes.CB_CHRPTR, 30, 0, "X(30)");
        ProcessedOrdersRec.addchild(ProcessedOrdersRec_Book_Title_POF);
        ProcessedOrdersRec_Qty_Required_POF= new DspFieldData("ProcessedOrdersRec_Qty_Required_POF", DspDataTypes.CB_FLOAT, 2, 0, "99");
        ProcessedOrdersRec.addchild(ProcessedOrdersRec_Qty_Required_POF);
        ProcessedOrdersRec_Title_Cost_POF= new DspFieldData("ProcessedOrdersRec_Title_Cost_POF", DspDataTypes.CB_FLOAT, 15, 2, "9");
        ProcessedOrdersRec.addchild(ProcessedOrdersRec_Title_Cost_POF);
        ProcessedOrdersRec_Title_Postage_POF= new DspFieldData("ProcessedOrdersRec_Title_Postage_POF", DspDataTypes.CB_FLOAT, 15, 2, "9");
        ProcessedOrdersRec.addchild(ProcessedOrdersRec_Title_Postage_POF);
        OrdersRec= new DspFieldData("OrdersRec", DspDataTypes.CB_NULL, 0, 0, " ");
        OrdersRec_EndOfOrders= new DspFieldData("OrdersRec_EndOfOrders", DspDataTypes.CB_SPLITERAL, 0, 0, " ");
        OrdersRec.addchild(OrdersRec_EndOfOrders);
        OrdersRec_Order_Number= new DspFieldData("OrdersRec_Order_Number", DspDataTypes.CB_CHRPTR, 7, 0, "X(7)");
        OrdersRec.addchild(OrdersRec_Order_Number);
        OrdersRec_Customer_Id= new DspFieldData("OrdersRec_Customer_Id", DspDataTypes.CB_CHRPTR, 5, 0, "X(5)");
        OrdersRec.addchild(OrdersRec_Customer_Id);
        OrdersRec_Book_Details= new DspFieldData("OrdersRec_Book_Details", DspDataTypes.CB_NULL, 0, 0, " ");
        OrdersRec.addchild(OrdersRec_Book_Details);
        OrdersRec_Book_Details_Book_Id= new DspFieldData("OrdersRec_Book_Details_Book_Id", DspDataTypes.CB_CHRPTR, 5, 0, "X(5)");
        OrdersRec_Book_Details.addchild(OrdersRec_Book_Details_Book_Id);
        OrdersRec_Book_Details_Qty_Required= new DspFieldData("OrdersRec_Book_Details_Qty_Required", DspDataTypes.CB_FLOAT, 2, 0, "99");
        OrdersRec_Book_Details.addchild(OrdersRec_Book_Details_Qty_Required);
        BookStatus= new DspFieldData("BookStatus", DspDataTypes.CB_CHRPTR, 2, 0, "XX");
        BookNum= new DspFieldData("BookNum", DspDataTypes.CB_FLOAT, 2, 0, "99");
        Copy_Postage= new DspFieldData("Copy_Postage", DspDataTypes.CB_FLOAT, 15, 2, "9");
        Cust_Address= new DspFieldData("Cust_Address", DspDataTypes.CB_CHRPTR, 40, 0, "X(40)");
        UnstringPtr= new DspFieldData("UnstringPtr", DspDataTypes.CB_FLOAT, 2, 0, "99");
        UnstringPtr_EndOfAddress= new DspFieldData("UnstringPtr_EndOfAddress", DspDataTypes.CB_INT, 0, 0, " ");
        UnstringPtr.addchild(UnstringPtr_EndOfAddress);
        Country_Code= new DspFieldData("Country_Code", DspDataTypes.CB_CHRPTR, 2, 0, "XX");
    }

    void perform() {
        Begin();
        Process_Orders();
        CreateProcessedOrder();
        GetCopyPostage();
    }
    public void Begin() {
        BufferedReader OrdersFilebr = OrdersFile_FO.getReader();
        OrdersFile_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_READ);
        BookStockFile_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_READ_WRITE);
        ProcessedOrdersFile_FO.setAccessMode(DspFileObject.ACCESSMODE.ACCESS_WRITE);
        // Read statement
        int i0 = OrdersFile_DI.read(OrdersFilebr);
        if(i0 == 1) {
            // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
            // in some cases it could be safely commented.
            OrdersRec_EndOfOrders.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
        }
        // Perform statement
        while ( !((OrdersRec == OrdersRec_EndOfOrders))) {
            // from para to para. : (XXX: 301-YTI)
            Process_Orders();
        }
        OrdersFile_FO.close();
        BookStockFile_FO.close();
        ProcessedOrdersFile_FO.close();
        // STOP statement
        // STOP RUN - nothing required. 
    }
    public void Process_Orders() {
        BufferedReader OrdersFilebr = OrdersFile_FO.getReader();
        // Perform statement
        // from para to para. : (XXX: 301-YTI)
        GetCopyPostage();
        // Perform statement
        for(BookNum.doubleValue = 1; !(BookNum.doubleValue > 10 || (OrdersRec_Book_Details_Book_Id(BookNum).valueStr == DspConstants.SPACES)); BookNum.doubleValue = BookNum.doubleValue + 1) {
            // Move statement
            BookStockRec_Book_Id_BSF.valueStr = OrdersRec_Book_Details_Book_Id(BookNum).valueStr;
            // Read statement
            BookStockFile_DI.readRandom((DspDataItem)BookStockFile_DI, "BookStockFile", "BookStockRec_Book_Id_BSF", 0, 0);
            // If-Else statement
            if(OrdersRec_Book_Details_Qty_Required(BookNum).doubleValue > BookStockRec_Qty_In_Stock_BSF.doubleValue) {
                // Move statement
                ProcessedOrdersRec_Qty_Required_POF.doubleValue = DspConstants.ZEROS;
            } 
            else {
                // Subtract statement
                BookStockRec_Qty_In_Stock_BSF.doubleValue = BookStockRec_Qty_In_Stock_BSF.doubleValue - OrdersRec_Book_Details_Qty_Required(BookNum).doubleValue;
                // Move statement
                ProcessedOrdersRec_Qty_Required_POF.doubleValue = OrdersRec_Book_Details_Qty_Required(BookNum).doubleValue;
                // Rewrite statement
                CobUtil.rewrite(BookStockFile_FO, BookStockRec, null);
            } 
            // Perform statement
            // from para to para. : (XXX: 301-YTI)
            CreateProcessedOrder();
        }
        // Read statement
        int i2 = OrdersFile_DI.read(OrdersFilebr);
        if(i2 == 1) {
            // SET statement. If looks misfit, could be an error: (XXX:910 - CTI)
            // in some cases it could be safely commented.
            OrdersRec_EndOfOrders.valueStr = 1; // (XXX:907 - CTI) - need boolean type, crosscheck the lval
        }
    }
    public void CreateProcessedOrder() {
        try {
            // Move statement
            ProcessedOrdersRec_Order_Number_POF.valueStr = OrdersRec_Order_Number.valueStr;
            // Move statement
            ProcessedOrdersRec_Customer_Id_POF.valueStr = OrdersRec_Customer_Id.valueStr;
            // Move statement
            ProcessedOrdersRec_Book_Title_POF.valueStr = BookStockRec_Book_Title_BSF.valueStr;
            // Compute statement
            ProcessedOrdersRec_Title_Cost_POF.doubleValue = ProcessedOrdersRec_Qty_Required_POF.doubleValue * BookStockRec_Copy_Price_BSF.doubleValue;
            // Compute statement
            ProcessedOrdersRec_Title_Postage_POF.doubleValue = ProcessedOrdersRec_Qty_Required_POF.doubleValue * Copy_Postage.doubleValue;
            // Write statement
            BufferedWriter BookStockFilebw = BookStockFile_FO.getWriter();
            ProcessedOrdersRec.write(BookStockFilebw);
        } catch(IOException ex) {
            // exception handing code
            System.out.println(ex.getMessage());
        }
    }
    public void GetCopyPostage() {
        // Call statement
        GetCustomerAddress prg0 = new GetCustomerAddress();
        CallParam p0 = new CallParam(OrdersRec_Customer_Id, true);
        prg0.addParam(p0);
        CallParam p1 = new CallParam(Cust_Address, false);
        prg0.addParam(p1);
        prg0.run();
        // Move statement
        UnstringPtr.doubleValue = 1;
        // Perform statement
        while ( !((UnstringPtr == UnstringPtr_EndOfAddress))) {
            // UNSTRING statement. 
            java.util.Vector <Object> fields0 = new java.util.Vector <Object>();
            fields0.add(Country_Code);
            java.util.Vector<String> delims0 = new java.util.Vector<String>();
            delims0.add(new String(","));
            delims0.add(new String(DspConstants.SPACES));
            CobUtil.unString(Cust_Address.valueStr, fields0, delims0, UnstringPtr.intValue);
        }
        // Call statement
        GetPostage prg1 = new GetPostage();
        CallParam p2 = new CallParam(Country_Code, true);
        prg1.addParam(p2);
        CallParam p3 = new CallParam(Copy_Postage, false);
        prg1.addParam(p3);
        prg1.run();
    }
}
