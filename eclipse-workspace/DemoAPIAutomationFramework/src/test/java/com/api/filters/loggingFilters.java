package com.api.filters;



import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;

public class loggingFilters implements Filter{
	
	private static final Logger logger = LogManager.getLogger(loggingFilters.class);
	@Override
	public Response filter(FilterableRequestSpecification requestSpec, FilterableResponseSpecification responseSpec,
			FilterContext ctx) {
		// TODO Auto-generated method stub
		logRequest(requestSpec);
		Response response = ctx.next(requestSpec, responseSpec);//Request is going to execute
		logResponse(response);
		return response;//test for assertion
	}
	
    public void logRequest(FilterableRequestSpecification requestSpec) {
    	  logger.info("Base URI : "+ requestSpec.getBaseUri());
    	  logger.info("Headers : "+ requestSpec.getHeaders());
    	  logger.info("Base URI : "+ requestSpec.getBody());
    }
    
    public void logResponse(Response response) {
  	   logger.info("status code : "+ response.getStatusCode());
  	 logger.info("response header : "+ response.headers());
  	 logger.info("response body : "+ response.getBody().prettyPrint());
  	
    }
}
