package com.karthik.newsportal.core.rajeev;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Modified;
import org.osgi.service.metatype.annotations.Designate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Component(immediate = true)
@Designate(ocd = rajeevConfiguration.class)
public class rajeevService {
	public static final Logger log = LoggerFactory.getLogger(rajeevService.class);
	
	String perNmae;
	int perExp;
	
	@Activate
	public void activate(rajeevConfiguration r) {
		log.info("activate method is activated");
		perNmae = r.name();
		perExp = r.experience();
		log.info(perNmae);
        log.info("rajevv experience: {}",perExp);
		 					
	}
	@Deactivate
	public void deactivate() {
		log.info("deactivate method is activated");
		
	}
	@Modified
	public void modified(rajeevConfiguration ra) {
		log.info("modified method is activated");
		log.info(ra.name());
		log.info("rajevv experience: {}",ra.experience());
		
		
		
		
	}
	
	

}
