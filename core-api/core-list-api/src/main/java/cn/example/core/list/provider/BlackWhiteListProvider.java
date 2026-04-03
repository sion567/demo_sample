package cn.example.core.list.provider;

import java.time.LocalDateTime;
import java.util.List;

public interface BlackWhiteListProvider {
    List<String> selectEnabledValues(String type, Integer value);
    void add(String type, Integer value, LocalDateTime expireTime);
    void remove(String type);
}
