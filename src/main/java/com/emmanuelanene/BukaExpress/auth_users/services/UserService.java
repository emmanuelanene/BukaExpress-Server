package com.emmanuelanene.BukaExpress.auth_users.services;

import com.emmanuelanene.BukaExpress.auth_users.dtos.UserDTO;
import com.emmanuelanene.BukaExpress.auth_users.entity.User;
import com.emmanuelanene.BukaExpress.response.Response;

import java.util.List;

public interface UserService {

    User getCurrentLoggedInUser();

    Response<List<UserDTO>> getAllUsers();

    Response<UserDTO> getOwnAccountDetails();

    Response<?> updateOwnAccount(UserDTO userDTO);

    Response<?> deactivateOwnAccount();

}
