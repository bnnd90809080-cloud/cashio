package com.cashio.wallet;

import com.cashio.user.AppUserRepository;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.util.Map;

@RestController
@RequestMapping("/api/wallet")
public class WalletController {

    private final AppUserRepository users;
    private final WalletRepository wallets;

    public WalletController(AppUserRepository users,
                            WalletRepository wallets) {
        this.users = users;
        this.wallets = wallets;
    }

    @GetMapping
    public Map<String, Object> myWallet(Principal principal) {
        var user = users.findByEmail(principal.getName())
            .orElseThrow();

        Wallet wallet = wallets.findByUserId(user.getId())
            .orElseGet(() -> {
                Wallet w = new Wallet();
                w.setUserId(user.getId());
                return wallets.save(w);
            });

        return Map.of(
            "balance", wallet.getBalance(),
            "currency", wallet.getCurrency()
        );
    }
}