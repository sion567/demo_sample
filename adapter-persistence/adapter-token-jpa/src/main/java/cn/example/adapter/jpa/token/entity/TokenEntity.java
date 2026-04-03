package cn.example.adapter.jpa.token.entity;

import cn.example.core.token.constant.TokenType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "sys_token")
public class TokenEntity {

    @Id
    @GeneratedValue
    public Integer id;

    @Column(unique = true)
    public String token;

    @Builder.Default
    @Enumerated(EnumType.ORDINAL) // 存数字 0/1
    public TokenType tokenType = TokenType.JWT;

    public boolean revoked;

    public boolean expired;

//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "user_id", insertable = false, updatable = false)
//    private UserEntity user;

    @Column(name = "user_id")
    private Long userId;
}
