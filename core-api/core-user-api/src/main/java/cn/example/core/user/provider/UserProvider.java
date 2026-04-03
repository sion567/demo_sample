package cn.example.core.user.provider;

public interface UserProvider {
    LoginUser loadUser(String username);
}
