package org.example.ebankservice.service;

import org.example.ebankservice.entities.EbankAccount;
import org.example.ebankservice.feign.CustomerRestClient;
import org.example.ebankservice.model.Customer;
import org.example.ebankservice.repository.EbankRepository;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
public class EbankService {

    private EbankRepository ebankRepository;
    private CustomerRestClient customerRestClient;
    public EbankService(EbankRepository ebankRepository, CustomerRestClient customerRestClient) {

        this.ebankRepository = ebankRepository;
        this.customerRestClient =customerRestClient;
    }
    @McpTool(description = "gel all bank accounts")
    public List<EbankAccount> getAllEbankAccount(){return ebankRepository.findAll();}


    @McpTool(description = "get bank account by id")
    public EbankAccount getEbankById(@McpToolParam(description = "the bank account id") String id) {
         EbankAccount ebankAccount=ebankRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("account not found"));
         ebankAccount.setCustomer(customerRestClient.getCustomerById(ebankAccount.getCustomerId()));
         return ebankAccount;
    }
    @McpTool(description = "save new bank account")
    public EbankAccount save(@McpToolParam(description = "the bank account tp save (balance, type, customerId)") EbankAccount ebankAccount){
        try {
            Customer customer= customerRestClient.getCustomerById(ebankAccount.getCustomerId());
            ebankAccount.setId(UUID.randomUUID().toString());
            ebankAccount.setCreatedAt(new Date());
            return  ebankRepository.save(ebankAccount);
        }catch (Exception e){
            throw  new RuntimeException(e.getMessage());
        }

    };
}
