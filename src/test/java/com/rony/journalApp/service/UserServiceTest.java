package com.rony.journalApp.service;

import com.rony.journalApp.entity.User;
import com.rony.journalApp.repository.UserRepo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;



import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

public class UserServiceTest {
    @InjectMocks
    UserService userService;
    @Mock
    UserRepo userRepo;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    public void test() {
        when(userRepo.findById("1")).thenReturn(Optional.of((User.builder()
                .id("1")
                .username("Moga")
                .password("242fhgf")
                .build())));

        User user = userService.getUserById("1");
        assertEquals("Moga", user.getUsername());
    }

    @ParameterizedTest
    @CsvSource({
            "1,2,3",
            "2,3,5"
    })
    public void testParametarized(int a, int b, int expected) {
        assertEquals(a+b,expected);
    }


}
