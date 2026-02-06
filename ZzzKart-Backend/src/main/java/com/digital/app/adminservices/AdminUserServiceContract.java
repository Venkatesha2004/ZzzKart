package com.digital.app.adminservices;

import com.digital.app.entites.User;

public interface AdminUserServiceContract {
public User modifyUser(Integer userId,String username,String email,String role);
public User getUserById(Integer userId);
}
