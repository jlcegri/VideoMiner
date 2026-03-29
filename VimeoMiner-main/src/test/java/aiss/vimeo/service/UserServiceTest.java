package aiss.vimeo.service;

import aiss.vimeo.model.User.User;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UserServiceTest {

    @Autowired
    UserService service;

    @Test
    @DisplayName("Get an specific user")
    void getUser() {
        User user = service.getUser("219369375");
        System.out.println(user);
    }
}