package org.example.ebankservice.contrellers;

import org.example.ebankservice.entities.EbankAccount;
import org.example.ebankservice.repository.EbankRepository;
import org.example.ebankservice.service.EbankService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class EbankRestController {

        private EbankService ebankService;

    public EbankRestController(EbankService ebankService) {
        this.ebankService = ebankService;
    }
    @GetMapping("/accounts")
    public List<EbankAccount> getAllEbanAccount()
    {return ebankService.getAllEbankAccount();}

    @GetMapping("/accounts/{id}")
    public EbankAccount getEbankById(@PathVariable String id) {
        return ebankService.getEbankById(id);
    }

    @PostMapping("/accounts")
    public EbankAccount save(@RequestBody EbankAccount ebankAccount){
        return  ebankService.save(ebankAccount);
    };
}
