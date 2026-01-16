package utils.factories;

public class ServiceObjectFactoryImpl <T>{
    private ServiceObjectFactory<T> serviceObjectFactory;

    public ServiceObjectFactoryImpl(ServiceObjectFactory<T> serviceObjectFactory){
        this.serviceObjectFactory = serviceObjectFactory;
    }

    public T getObject(){
        return serviceObjectFactory.getObject();
    }
}
