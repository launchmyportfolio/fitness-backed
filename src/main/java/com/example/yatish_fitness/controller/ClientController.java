package com.example.yatish_fitness.controller;

import com.example.yatish_fitness.model.Client;
import com.example.yatish_fitness.service.ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clients")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ClientController {

    private final ClientService service;

    @PostMapping
    public Client register(@RequestBody Client client) {
        client.setPaymentStatus(true);
        return service.save(client);
    }

    @GetMapping
    public List<Client> getAll() {
        return service.getAll();
    }
}
