package services;

import java.security.InvalidParameterException;

public class BrazilInterestService implements InterestService{

    private Double interstRate;

    public BrazilInterestService(Double interstRate) {
        this.interstRate = interstRate;
    }

    @Override
    public Double getInterestRate() {
        return interstRate;
    }
}
