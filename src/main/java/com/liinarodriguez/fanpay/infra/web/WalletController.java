package com.liinarodriguez.fanpay.infra.web;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.liinarodriguez.fanpay.application.dto.BuyTokensRequest;
import com.liinarodriguez.fanpay.application.dto.GiftTokensRequest;
import com.liinarodriguez.fanpay.application.dto.TransactionResponse;
import com.liinarodriguez.fanpay.application.usecase.PurchaseTokens;
import com.liinarodriguez.fanpay.application.usecase.GiftTokens;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/wallet")
public class WalletController {
    private final PurchaseTokens purchaseTokens;
    private final GiftTokens giftTokens;
    // private final GetBalance getBalance;
    // private final GetCode getCode;
    

    public WalletController(PurchaseTokens purchaseTokens, GiftTokens giftTokens){
        this.purchaseTokens = purchaseTokens;
        this.giftTokens = giftTokens;
    }


    @PostMapping("/purchase")
    public TransactionResponse purchase(@RequestBody BuyTokensRequest request ){
        return purchaseTokens.execute(request);
    }

    @PostMapping("/gift")
    public TransactionResponse gift(@RequestBody GiftTokensRequest request ){
        return giftTokens.execute(request);
    }

    // @GetMapping("/balance")
    // public PurchaseResponse getBalance(@PathVariable Long userId ){
    //     return getBalance.execute(request);
    // }

    // @GetMapping("/code")
    // public PurchaseResponse getCode(@PathVariable Long userId){
    //     return getCode.execute(request);
    // }
}
