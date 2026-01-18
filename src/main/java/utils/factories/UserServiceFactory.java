package utils.factories;

import objects.User;
import services.UserService;

public class UserServiceFactory implements ServiceObjectFactory<UserService> {

    @Override
    public UserService getObject() {
        return new UserService();
    }
}
