package com.bean.myApp;

import java.util.List;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class MyApplication implements ApplicationRunner {

	@Override
	public void run(ApplicationArguments args) throws Exception {

		if (args.containsOption("Apple")) {
			List<String> lst = args.getOptionValues("Apple");

			if (lst.get(0).equals("true")) {
				System.out.println("Apple :: availabe");

			} else
				System.out.println("Apple :: not found.");
		} else

			System.out.println("Apple :: not found.");
	}

}
