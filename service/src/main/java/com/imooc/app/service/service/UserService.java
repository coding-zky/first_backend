package com.imooc.app.service.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.imooc.app.common.dto.UserDTO;

public interface UserService {

    Page<UserDTO> listUsers(Integer page, Integer size, String keyword);

    UserDTO createUser(UserDTO dto);

    UserDTO updateUser(Long id, UserDTO dto);

    void deleteUser(Long id);
}
