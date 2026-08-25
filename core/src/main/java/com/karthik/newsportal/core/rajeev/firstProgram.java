package com.karthik.newsportal.core.rajeev;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Modified;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component()
public class firstProgram {
	public static final Logger log = LoggerFactory.getLogger(firstProgram.class);
	
	@Activate
	public void activate() {
		log.info("activate method is activated");
	}
	@Deactivate
	public void deactivate() {
		log.info("deactivate method is activated");
		
	}
	@Modified
	public void modified() {
		log.info("modified method is activated");
		
	}

}
