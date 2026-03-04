class Bill {
    int billId;
    double billAmount;
    boolean isFinalBill;
    boolean isLatestbill;
    boolean isBilloverdue;
    String billissuedate;
    String billDueDate;
    String billInvoiceNo;

    Bill() {
        System.out.println("Bill Constructor is invoked");
    }

    public void printBillDetails() {
        System.out.println("The BillId is " + billId);
        System.out.println("The bill amount is " + billAmount);
        System.out.println("Final Bill: " + isFinalBill);
        System.out.println("Latest bill: " + isLatestbill);
        System.out.println("Bill OverDue: " + isBilloverdue);
        System.out.println("Bill issue date: " + billissuedate);
        System.out.println("Bill due date: " + billDueDate);
        System.out.println("Bill InvoiceNo: " + billInvoiceNo);
    }
}
		
	
