class BillExecutor {
    public static void main(String[] args) {

        Bill bill = new Bill();

        bill.billId = 1;
        bill.billAmount = 899.99;
        bill.isFinalBill = true;
        bill.isLatestbill = true;
        bill.isBilloverdue = false;
        bill.billissuedate = "02-03-2026";
        bill.billDueDate = "03-04-2026";
        bill.billInvoiceNo = "Bill123";

        bill.printBillDetails();
    }
}