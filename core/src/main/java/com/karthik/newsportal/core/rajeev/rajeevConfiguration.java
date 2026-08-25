package com.karthik.newsportal.core.rajeev;

import org.osgi.service.metatype.annotations.AttributeDefinition;
import org.osgi.service.metatype.annotations.ObjectClassDefinition;

@ObjectClassDefinition(name = "rajconf")
public @interface rajeevConfiguration {
	
	@AttributeDefinition(name="Name of the",description ="Description of name " )
	public String name() default "raj" ;
	
	@AttributeDefinition(name="Experience",description ="Experience Desciption " )
	public int experience() default 4 ;
	

}
