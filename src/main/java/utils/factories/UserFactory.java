package utils.factories;

import objects.Address;
import objects.Company;
import objects.Geo;
import objects.User;

public class UserFactory {

    public static User getNewValidUser(){
        User user = User.builder()
                .name("Nina")
                .username("nina03")
                .email("nina@example.com")
                .address(Address.builder()
                        .street("Manzanos")
                        .suite("78")
                        .city("CMDX")
                        .zipcode("8955")
                        .geo(Geo.builder()
                                .lat(5421)
                                .lng(-54545)
                                .build())
                        .build())
                .phone("5489-566595-655")
                .website("nina.com")
                .company(Company.builder()
                        .name("nina corp").catchPhrase("random catch phrase").bs("bs example").build())
                .build();
        return user;
    }


    public static User getValidUserToUpdate(){
        User user =
                User.builder()
                        .id(1)
                        .name("Jimena Acevedo")
                        .username("Bret")
                        .email("Sincere@april.biz")
                        .address(Address.builder()
                                .street("Kulas Light")
                                .suite("Apt. 556")
                                .city("Gwenborough")
                                .zipcode("92998-3874")
                                .geo(Geo.builder()
                                        .lat(-37.3159)
                                        .lng(81.1496)
                                        .build())
                                .build())
                        .phone("1-770-736-8031 x56442")
                        .website("hildegard.org")
                        .company(Company.builder()
                                .name("Romaguera-Crona")
                                .catchPhrase("Multi-layered client-server neural-net")
                                .bs("harness real-time e-markets")
                                .build())
                        .build();
        return user;
    }
}
