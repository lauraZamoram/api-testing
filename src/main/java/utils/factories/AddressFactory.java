package utils.factories;

import objects.Address;

public class AddressFactory implements ServiceObjectFactory<Address>{
    @Override
    public Address getObject() {
        return new Address();
    }
}
