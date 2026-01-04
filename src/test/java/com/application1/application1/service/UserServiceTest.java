package com.application1.application1.service;

import com.application1.application1.Repository.UserRepository;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
@Disabled
@SpringBootTest
public class UserServiceTest {

    @Autowired
    private UserRepository userRepository;

    @Disabled
    @Test
    public void testALl(){
        assertEquals(4,2+2);
    }

    @Disabled
    @Test
    public void testByUsername(){
        assertNotNull(userRepository.findByUsername("Ram"));
    }
}
