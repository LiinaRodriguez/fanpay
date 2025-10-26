package com.liinarodriguez.fanpay.infra.web;

import com.liinarodriguez.fanpay.application.dto.TransactionResponse;
import com.liinarodriguez.fanpay.application.usecase.GetUserTransactions;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/transactions")
public class TransactionController {
    private final GetUserTransactions getUserTransactions;

    public TransactionController(GetUserTransactions getUserTransactions) {
        this.getUserTransactions = getUserTransactions;
    }

    @GetMapping("/{userId}")
    public List<TransactionResponse> getTransactionsByUser(@PathVariable Long userId){
        return getUserTransactions.execute(userId);
    }
    
}




