package in.varadeep.foodiesapi.service;

import in.varadeep.foodiesapi.io.UserRequest;
import in.varadeep.foodiesapi.io.UserResponse;

public interface UserService {
    UserResponse registerUser(UserRequest request);
    String findByUserId();
}
