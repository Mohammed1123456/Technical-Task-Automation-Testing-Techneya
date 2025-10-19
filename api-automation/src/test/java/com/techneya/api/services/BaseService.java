package com.techneya.api.services;

import com.techneya.config.ConfigFactory;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class BaseService {
    
    protected static final Logger logger = LogManager.getLogger(BaseService.class);
    protected static final String BASE_URL = ConfigFactory.getConfig().apiBaseUrl();
    
    static {
        RestAssured.baseURI = BASE_URL;
    }

    protected RequestSpecification getRequestSpec() {
        return RestAssured
                .given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .log().all()  // Log all request details
                .log().headers()  // Log request headers
                .log().body();  // Log request body
    }

    protected int getStatusCode(Response response) {
        return response.getStatusCode();
    }

    protected long getResponseTime(Response response) {
        return response.getTime();
    }

    protected boolean isSuccessful(Response response) {
        int statusCode = response.getStatusCode();
        return statusCode >= 200 && statusCode < 300;
    }
}

