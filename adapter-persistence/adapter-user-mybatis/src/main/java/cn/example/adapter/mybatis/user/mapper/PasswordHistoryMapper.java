package cn.example.adapter.mybatis.user.mapper;

import java.time.LocalDateTime;
import java.util.List;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import cn.example.adapter.mybatis.user.entity.PasswordHistory;

@Mapper
public interface PasswordHistoryMapper extends BaseMapper<PasswordHistory> {

    /**
     * 根据用户ID查询密码历史记录
     * @param userId 用户ID
     * @return 密码历史记录列表
     */
    @Select("SELECT * FROM user_password_history WHERE user_id = #{userId} ORDER BY create_time DESC")
    List<PasswordHistory> selectByUserId(Long userId);

    /**
     * 查询用户最近N条密码历史记录
     * @param userId 用户ID
     * @param limit 数量限制
     * @return 密码历史记录列表
     */
    @Select("SELECT * FROM user_password_history WHERE user_id = #{userId} ORDER BY create_time DESC LIMIT #{limit}")
    List<PasswordHistory> selectRecentPasswords(@Param("userId") Long userId, @Param("limit") int limit);

    /**
     * 删除指定时间之前的密码历史记录
     * @param userId 用户ID
     * @param beforeTime 时间界限
     * @return 影响行数
     */
    @Delete("DELETE FROM user_password_history WHERE user_id = #{userId} AND create_time < #{beforeTime}")
    int deleteOldPasswords(@Param("userId") Long userId, @Param("beforeTime") LocalDateTime beforeTime);


    /**
     * 删除用户所有密码历史记录
     * @param userId 用户ID
     * @return 影响行数
     */
    @Delete("DELETE FROM user_password_history WHERE user_id = #{userId}")
    int deleteByUserId(Long userId);


    /**
     * 检查密码是否存在于历史记录中
     * @param userId 用户ID
     * @param passwordHash 密码哈希值
     * @return 是否存在
     */
     @Select("SELECT COUNT() > 0 FROM user_password_history WHERE user_id = #{userId} AND password_hash = #{passwordHash}")
     boolean existsPasswordInHistory(@Param("userId") Long userId, @Param("passwordHash") String passwordHash);
 }