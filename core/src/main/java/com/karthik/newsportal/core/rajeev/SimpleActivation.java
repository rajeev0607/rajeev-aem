package com.karthik.newsportal.core.rajeev;



import org.osgi.service.component.annotations.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.day.cq.workflow.WorkflowException;
import com.day.cq.workflow.WorkflowSession;
import com.day.cq.workflow.exec.WorkItem;
import com.day.cq.workflow.exec.WorkflowProcess;
import com.day.cq.workflow.metadata.MetaDataMap;

 
@Component(service=WorkflowProcess.class, 
property="process.label=simpleworkflow"
		)

public class SimpleActivation implements WorkflowProcess {
	 private static final Logger LOG = LoggerFactory.getLogger("SimpleWorkflow.class");
	@Override
	public void execute(WorkItem item, WorkflowSession session, MetaDataMap args) throws WorkflowException {
		 LOG.info("===== Inside Simple Workflow =====");

	        String payload = item.getWorkflowData().getPayload().toString();

	        LOG.info("Payload Path: {}", payload);

	        LOG.info("===== Workflow Completed =====");
		
	}

}
