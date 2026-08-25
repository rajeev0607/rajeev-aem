package com.karthik.newsportal.core.schedulers;

import org.osgi.service.component.annotations.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component(service=Runnable.class, immediate = true, property={"scheduler.expression = */5 * * * * ?"})
public class TeskVamsi implements Runnable {
	
	private static final Logger log = LoggerFactory.getLogger(TestSchedule.class);

	@Override
	public void run() {
		log.info("Inside TestScheduler -- rajeev test case");
		
		
	}

}
