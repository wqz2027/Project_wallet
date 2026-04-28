package com.wallet.controller;

import com.wallet.common.Result;
import com.wallet.entity.Wallet;
import com.wallet.store.DataStore;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/wallet")
public class WalletController {

    @GetMapping("/info")
    public Result<Map<String, Object>> getWalletInfo(@RequestAttribute("username") String username) {
        Wallet wallet = DataStore.getWalletByUsername(username);
        if (wallet == null) {
            return Result.error("钱包不存在");
        }

        Map<String, Object> data = new HashMap<>();
        data.put("username", wallet.getUsername());
        data.put("balance", wallet.getBalance());
        return Result.success(data);
    }
}