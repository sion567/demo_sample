package cn.example.adapter.mybatis.token.mapper;

import java.util.List;
import java.util.Optional;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import cn.example.adapter.mybatis.token.entity.TokenEntity;
import cn.example.common.model.Token;

@Mapper
public interface TokenMapper extends BaseMapper<TokenEntity> {

    @Select(value = """
      select t from Token t inner join User u
      on t.user.id = u.id
      where u.id = :id and (t.expired = false or t.revoked = false)
      """)
    List<TokenEntity> findAllValidTokenByUser(Integer id);

    @Select("SELECT * FROM Token WHERE token = #{token}")
    Optional<TokenEntity> findByToken(String token);

    @Update("UPDATE Token t SET t.expired = true, t.revoked = true WHERE t.user.id = :userId AND (t.expired = false OR t.revoked = false)")
    void deactivateAllUserTokens(@Param("userId") Integer userId);
}
