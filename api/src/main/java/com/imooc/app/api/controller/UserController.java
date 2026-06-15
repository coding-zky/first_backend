package com.imooc.app.api.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.imooc.app.common.dto.UserDTO;
import com.imooc.app.common.result.Result;
import com.imooc.app.service.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@Tag(name = "用户管理", description = "用户 CRUD 接口")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    @Operation(summary = "分页查询用户列表")
    public Result<Page<UserDTO>> list(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String keyword) {
        return Result.success(userService.listUsers(page, size, keyword));
    }

    @PostMapping
    @Operation(summary = "新增用户")
    public Result<UserDTO> create(@Valid @RequestBody UserDTO dto) {
        return Result.success(userService.createUser(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "编辑用户")
    public Result<UserDTO> update(@PathVariable Long id, @Valid @RequestBody UserDTO dto) {
        return Result.success(userService.updateUser(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除用户")
    public Result<Void> delete(@PathVariable Long id) {
        userService.deleteUser(id);
        return Result.success();
    }
}
