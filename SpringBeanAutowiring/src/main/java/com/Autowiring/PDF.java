package com.Autowiring;

public class PDF implements ReportCreater {

	@Override
	public void createReport(int pages) {
		
		System.out.println("PDF :: created reports with pages "+ pages);

	}

}
