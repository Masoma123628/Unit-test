package com.qa.login.tests;

import com.qa.login.model.User;
import com.qa.login.repository.UserRepository;
import com.qa.login.service.LoginService;
import org.mockito.Mockito;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginServiceTest {
    private UserRepository repo;
    private LoginService loginService;

    @BeforeMethod
    public void setup(){
        repo = Mockito.mock(UserRepository.class);
        loginService = new LoginService(repo);
    }

    @Test
    public void validLogin_shouldReturnTrue(){

        User mockUser = new User("standard_user","secret_sauce");

        Mockito.when(repo.findUser("standard_user"))
                .thenReturn(mockUser);

        boolean result =
                loginService.login("standard_user","secret_sauce");

        Assert.assertTrue(result);

    }

    @Test
    public void invalidPassword_shouldReturnFalse(){

        User mockUser = new User("standard_user","secret_sauce");

        Mockito.when(repo.findUser("standard_user"))
                .thenReturn(mockUser);

        boolean result =
                loginService.login("standard_user","wrong_password");

        Assert.assertFalse(result);

    }

    @Test
    public void userNotExists_shouldReturnFalse(){

        Mockito.when(repo.findUser("ghost"))
                .thenReturn(null);

        boolean result =
                loginService.login("ghost","pass");

        Assert.assertFalse(result);
    }

}

