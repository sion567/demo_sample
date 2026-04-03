package cn.example.adapter.mybatis.user.mapper;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import cn.example.adapter.mybatis.user.entity.User;


@Mapper
public interface UserMapper extends BaseMapper<User> {

    /**
     * 根据用户名查询用户
     * @param username 用户名
     * @return 用户实体
     */
    @Select("SELECT * FROM sys_user WHERE user_name = #{username} AND status = 0")
    Optional<User> selectByUsername(String username);

    /**
     * 根据用户ID查询用户
     * @param userId 用户ID
     * @return 用户实体
     */
    @Select("SELECT * FROM sys_user WHERE user_id = #{userId}")
    User selectUserById(Long userId);

    /**
     *  更新用户信息
     * @param user 用户实体
     * @return 影响行数
     */
    @Update("UPDATE sys_user SET email=#{email}, phone=#{phone}, real_name=#{realName}, update_time=#{updateTime} " +
            "WHERE user_id=#{userId}")
    int updateUser(User user);
    /**

     更新用户密码
     @param userId 用户ID
     @param passwordHash 新密码哈希
     @param salt 新盐值
     @param updateTime 更新时间
     @return 影响行数
     */
    @Update("UPDATE sys_user SET password_hash=#{passwordHash}, salt=#{salt}, update_time=#{updateTime} " +
            "WHERE user_id=#{userId}")
    int updatePassword(@Param("userId") Long userId,
                       @Param("passwordHash") String passwordHash,
                       @Param("salt") String salt,
                       @Param("updateTime") LocalDateTime updateTime);
    /**

     删除用户
     @param userId 用户ID
     @return 影响行数
     */
    @Delete("DELETE FROM sys_user WHERE user_id = #{userId}")
    int deleteUser(Long userId);

    /**
     查询所有用户
     @return 用户列表
     */
    @Select("SELECT * FROM sys_user")
    List<User> selectAllUsers();

    /**
     根据邮箱查询用户
     @param email 邮箱
     @return 用户实体
     */
    @Select("SELECT * FROM sys_user WHERE email = #{email}")
    User selectUserByEmail(String email);

    /**
     更新用户最后登录时间
     @param userId 用户ID
     @param lastLoginTime 最后登录时间
     @return 影响行数
     */
    @Update("UPDATE sys_user SET last_login_time=#{lastLoginTime} WHERE user_id=#{userId}")
    int updateLastLoginTime(@Param("userId") Long userId, @Param("lastLoginTime") LocalDateTime lastLoginTime);

    /**
     * 增加登录失败次数
     * @param userId
     * @return
     */
    @Update("UPDATE sys_user SET login_failure_count=login_failure_count+1 WHERE user_id=#{userId}")
    int incrementLoginFailureCount(Long userId);

    /**
     * 重置登录失败次数
     * @param userId 用户ID
     * @return
     */
    @Update("UPDATE sys_user SET login_failure_count=0 WHERE user_id=#{userId}")
    int resetLoginFailureCount(Long userId);

    /**
     * 锁定用户账户
     * @param userId 用户ID
     * @param lockedUntil 锁定截止时间
     * @return 影响行数
     */
    @Update("UPDATE sys_user SET account_locked_until=#{lockedUntil} WHERE user_id=#{userId}")
    int lockUserAccount(@Param("userId") Long userId, @Param("lockedUntil") LocalDateTime lockedUntil);
}
