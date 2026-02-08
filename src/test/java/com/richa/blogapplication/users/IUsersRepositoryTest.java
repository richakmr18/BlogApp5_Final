/*
package com.richa.blogapplication.users;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;


@DataJpaTest  //this test is only for repository
public class IUsersRepositoryTest {

    @Autowired
    private IUsersRepository usersRepository;

//    @MockBean
//    private UserService userService;

    @Test
    public void createUser() {

        Users userEntity = Users.builder()
                .userName("Richa")
                .email("richa.kumari@gmail.com")
                .password("12345")
                .build();
        var user = usersRepository.save(userEntity);
        Assertions.assertNotNull(user.getId());
    }

    @Test
    public void findByUserName() {
        Users userEntity1 = new Users(
                "johndoe123",
                "john@gmail.com",
                "pass1234", "", "", ""
        );
        Users userEntity2 = new Users(
                "jack",
                "jack@gmail.com",
                "pass123",
                "", "", ""
        );
        usersRepository.save(userEntity1);
        usersRepository.save(userEntity2);

        var user1 = usersRepository.findByUserName(("johndoe123"));
        var user2 = usersRepository.findByUserName(("jack"));

        Assertions.assertEquals("john@gmail.com", user1.getEmail());
        Assertions.assertEquals("jack@gmail.com", user2.getEmail());
    }

}*/