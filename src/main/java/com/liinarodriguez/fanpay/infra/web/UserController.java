package com.liinarodriguez.fanpay.infra.web;

import com.liinarodriguez.fanpay.application.dto.UserLoginRequest;
import com.liinarodriguez.fanpay.application.dto.UserRegistrationRequest;
import com.liinarodriguez.fanpay.application.dto.UserResponse;
import com.liinarodriguez.fanpay.application.usecase.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/users")
public class UserController {

    private final RegisterUser registerUser;
    private final LoginUser loginUser;

    public UserController(RegisterUser registerUser, LoginUser loginUser) {
        this.registerUser = registerUser;
        this.loginUser = loginUser;

    }

    @PostMapping("/register")
    @Operation(summary = "Register a new user", description = "Create user")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "User registered!"),
        @ApiResponse(responseCode = "400", description = "Invalid data")
    })
    public UserResponse register(@RequestBody UserRegistrationRequest request) {
        return registerUser.execute(request);  
    }

    @PostMapping("/login")
    public UserResponse login(@RequestBody UserLoginRequest request){
        return loginUser.execute(request);
    }

    // @GetMapping("/{userId}")
    // public UserResponse getUserProfile(@PathVariable Long userId){
    //     return getUserProfile.execute(userId);
    // }

    // @GetMapping("/{userId}/referral-code")
    // public UserResponse getReferralCode(@PathVariable Long userId){
    //     return getReferralCode.execute(userId);
    // }

    // @PostMapping("/recover-password")
    // public UserResponse recoverPassword(@RequestBody RecoverPasswordRequest request){
    //     return new String("imgrgi");
    // }

    // @PostMapping("/2fa/verify")
    // public LoginResponse verify2FA(@RequestBody TwoFactorRequest request) {
    //     return verify2FA.execute(request);
    // }
}
