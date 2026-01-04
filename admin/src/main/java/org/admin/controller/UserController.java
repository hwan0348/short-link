package org.admin.controller;

import lombok.RequiredArgsConstructor;
import org.admin.common.convention.result.Result;
import org.admin.common.enums.UserErrorCodeEnum;
import org.admin.dto.resp.UserRespDTO;
import org.admin.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
/**
 * 用户管理控制层
 */
@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    /**
     * 根据用户名查询用户信息
     */
    @GetMapping("/api/shortlink/v1/user/{username}")
    public Result<UserRespDTO> getUserByUsername(@PathVariable("username") String username) {
        UserRespDTO result = userService.getUserByUsername(username);
        if (result == null) {
            return new Result<UserRespDTO>().setCode(UserErrorCodeEnum.USER_NULL.code()).setMessage("用户查询为空");
        } else {
            return new Result<UserRespDTO>().setCode("0").setData(result);
        }
    }
}
