package cn.example.adapter.jpa.token.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import cn.example.adapter.jpa.token.entity.TokenEntity;

public interface TokenRepository extends JpaRepository<TokenEntity, Integer> {

    @Query(value = """
      select t from TokenEntity t
      where t.userId = :id and (t.expired = false or t.revoked = false)
      """)
    List<TokenEntity> findAllValidTokenByUser(Integer id);

    Optional<TokenEntity> findByToken(String token);

    @Modifying
    @Query("UPDATE TokenEntity t SET t.expired = true, t.revoked = true WHERE t.userId = :userId AND (t.expired = false OR t.revoked = false)")
    void deactivateAllUserTokens(@Param("userId") Integer userId);
}
