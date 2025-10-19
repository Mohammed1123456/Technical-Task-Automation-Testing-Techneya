package com.techneya.api.services;

import com.techneya.api.models.ZipCodeResponse;
import io.restassured.response.Response;

public class PostalCodeService extends BaseService {
    
    private static final String POSTAL_CODE_ENDPOINT = "/{country}/{postalCode}";

    public Response getPostalCodeInfo(String country, String postalCode) {
        logger.info("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        logger.info("API REQUEST: Fetching postal code info");
        logger.info("Country: {}", country);
        logger.info("Postal Code: {}", postalCode);
        logger.info("Endpoint: {}", POSTAL_CODE_ENDPOINT);
        
        Response response = getRequestSpec()
                .pathParam("country", country)
                .pathParam("postalCode", postalCode)
                .when()
                .get(POSTAL_CODE_ENDPOINT)
                .then()
                .log().all()  // REST Assured logging
                .extract()
                .response();
        
        // Custom response logging
        logger.info("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        logger.info("API RESPONSE:");
        logger.info("Status Code: {}", response.getStatusCode());
        logger.info("Status Line: {}", response.getStatusLine());
        logger.info("Response Time: {} ms", response.getTime());
        logger.info("Content Type: {}", response.getContentType());
        logger.info("Response Body: {}", response.getBody().asString());
        logger.info("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        
        return response;
    }

    public ZipCodeResponse getPostalCodeInfoAsObject(String country, String postalCode) {
        Response response = getPostalCodeInfo(country, postalCode);
        
        if (isSuccessful(response)) {
            ZipCodeResponse zipCodeResponse = response.as(ZipCodeResponse.class);
            logger.info("Successfully parsed response to ZipCodeResponse object");
            logger.info("Parsed Data - Country: {}, Post Code: {}, Places Count: {}", 
                zipCodeResponse.getCountry(), 
                zipCodeResponse.getPostCode(), 
                zipCodeResponse.getPlaces() != null ? zipCodeResponse.getPlaces().size() : 0);
            return zipCodeResponse;
        }
        
        logger.error("Failed to fetch postal code info. Status code: {}", getStatusCode(response));
        logger.error("Response body: {}", response.getBody().asString());
        return null;
    }
}

