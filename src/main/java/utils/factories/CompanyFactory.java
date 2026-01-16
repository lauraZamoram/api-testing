package utils.factories;

import objects.Company;

public class CompanyFactory implements ServiceObjectFactory<Company>{
    @Override
    public Company getObject() {
        return new Company();
    }
}
