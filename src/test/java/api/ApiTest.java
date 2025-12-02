package api;

import org.testng.annotations.Test;
import steps.RateSteps;
import validators.RateValidator;

public class ApiTest {
    private final RateSteps steps = new RateSteps();
    private final RateValidator validator = new RateValidator();

    @Test
    public void checkRates(){
        String response = steps.getRateResponse();

        validator.validateHeaders();

        validator.validateKeys();

        validator.validateSchema();

        validator.validateRegex(response);
    }
}
