package com.wallet.controller;

import com.wallet.common.Result;
import com.wallet.entity.Transaction;
import com.wallet.store.DataStore;
import org.springframework.web.bind.annotation.*;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/transaction")
public class TransactionController {

    private final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    @GetMapping("/list")
    public Result<List<Map<String, Object>>> getTransactionList(
            @RequestAttribute("username") String username,
            @RequestParam(value = "limit", required = false) Integer limit) {

        List<Transaction> transactions = DataStore.getTransactionsByUsername(username);

        if (limit != null && limit > 0 && transactions.size() > limit) {
            transactions = transactions.subList(0, limit);
        }

        List<Map<String, Object>> result = new ArrayList<>();
        for (Transaction t : transactions) {
            Map<String, Object> item = new HashMap<>();
            item.put("id", t.getId());
            item.put("type", t.getType());
            item.put("amount", t.getAmount());
            item.put("remark", t.getRemark());
            item.put("createTime", sdf.format(t.getCreateTime()));
            result.add(item);
        }

        return Result.success(result);
    }
}