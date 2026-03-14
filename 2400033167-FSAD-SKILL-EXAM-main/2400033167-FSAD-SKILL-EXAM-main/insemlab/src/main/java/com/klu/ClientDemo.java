package com.klu;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ClientDemo implements CommandLineRunner {

    @Autowired
    Repo repo;

    @Override
    public void run(String... args) {

        Shipments s = new Shipments(1,"Amazon","2026-03-12","Delivered");

        repo.save(s);
        System.out.println("Inserted");

        repo.deleteShipment(1);
        System.out.println("Deleted");
    }
}