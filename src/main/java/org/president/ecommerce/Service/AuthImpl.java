package org.president.ecommerce.Service;

import org.antlr.v4.runtime.Token;
import org.president.ecommerce.DTO.Request.AuthRequest;
import org.president.ecommerce.DTO.Request.RegisterRequest;
import org.president.ecommerce.DTO.Response.AuthResponse;
import org.president.ecommerce.DTO.Response.UserDto;

public interface AuthImpl {
    UserDto register(RegisterRequest request);
    AuthResponse login(AuthRequest request);
    void logout(Token token);


}
