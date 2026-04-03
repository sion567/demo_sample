package cn.example.logic.service.list.service;

import java.util.List;

import org.springframework.stereotype.Service;

import cn.example.core.list.provider.BlackWhiteListProvider;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BlackWhiteListService {
    private final BlackWhiteListProvider provider;

    public boolean isIpAllowed(String ip) {
        List<String> whiteIps = provider.selectEnabledValues("IP", 1);
        if (!whiteIps.isEmpty()) {
            return whiteIps.contains(ip);
        }

        List<String> blackIps = provider.selectEnabledValues("IP", 2);
        return !blackIps.contains(ip);
    }

    public boolean isUserAllowed(String username) {
        List<String> blackUsers = provider.selectEnabledValues("USER", 2);
        if (blackUsers.contains(username)) {
            return false;
        }

        List<String> whiteUsers = provider.selectEnabledValues("USER", 1);
        if (!whiteUsers.isEmpty()) {
            return whiteUsers.contains(username);
        }
        return true;
    }

    public boolean isPathAllowed(String path) {
        return false;
    }
}
