package com.Autowiring;

public class ReportManager {
	
	ReportCreater reportCreater;
	
	private int pages;
	
	public ReportManager(int pages) {
		this.pages =pages;
	}
	
	public ReportManager(ReportCreater reportCreater) {
		System.out.println("Report manager :: constructor");
		this.reportCreater =reportCreater;
	}
	
	public void setReportCreater(ReportCreater reportCreater) {
		System.out.println("report manager :: setter method");
		this.reportCreater = reportCreater;
	}
	
	public void setPages(int pages) {
		this.pages=pages;
	}
	
	
	public void printReport() {
		
		reportCreater.createReport(pages);
	}

}
