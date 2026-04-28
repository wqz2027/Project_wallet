package com.wallet.store;

import com.wallet.entity.Transaction;
import com.wallet.entity.User;
import com.wallet.entity.Wallet;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class DataStore {
    private static final Map<String, User> users = new ConcurrentHashMap<>();
    private static final Map<String, Wallet> wallets = new ConcurrentHashMap<>();
    private static final List<Transaction> transactions = new ArrayList<>();

    static {
        initData();
    }

    private static void initData() {
        users.put("user", new User("user", "123456"));
        wallets.put("user", new Wallet("user", new BigDecimal("10000.00")));

        transactions.add(new Transaction(1L, "user", 0, new BigDecimal("5000.00"), "工资收入", new Date(System.currentTimeMillis() - 86400000 * 3)));
        transactions.add(new Transaction(2L, "user", 1, new BigDecimal("500.00"), "购物支出", new Date(System.currentTimeMillis() - 86400000 * 2)));
        transactions.add(new Transaction(3L, "user", 0, new BigDecimal("2000.00"), "奖金收入", new Date(System.currentTimeMillis() - 86400000 * 1)));
        transactions.add(new Transaction(4L, "user", 1, new BigDecimal("300.00"), "餐饮支出", new Date(System.currentTimeMillis() - 3600000 * 5)));
        transactions.add(new Transaction(5L, "user", 1, new BigDecimal("150.00"), "交通支出", new Date(System.currentTimeMillis() - 3600000 * 2)));
        transactions.add(new Transaction(6L, "user", 0, new BigDecimal("800.00"), "兼职收入", new Date(System.currentTimeMillis() - 3600000 * 1)));
    }

    public static User getUserByUsername(String username) {
        return users.get(username);
    }

    public static Wallet getWalletByUsername(String username) {
        return wallets.get(username);
    }

    public static List<Transaction> getTransactionsByUsername(String username) {
        List<Transaction> result = new ArrayList<>();
        for (Transaction t : transactions) {
            if (t.getUsername().equals(username)) {
                result.add(t);
            }
        }
        result.sort((a, b) -> b.getCreateTime().compareTo(a.getCreateTime()));
        return result;
    }
}