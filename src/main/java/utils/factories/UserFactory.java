package utils.factories;

import objects.User;

public class UserFactory implements ServiceObjectFactory<User>{
    @Override
    public User getObject() {
        return new User();
    }
}
