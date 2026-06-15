package com.imooc.app.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.imooc.app.dao.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {
}
