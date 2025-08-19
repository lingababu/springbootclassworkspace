package com.Autowiring;

public class Excel implements ReportCreater {

	@Override
	public void createReport(int pages) {
		
		System.out.println("Excel :: created report with pages "+ pages);

	}

}
