package com.klu;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface Repo extends JpaRepository<Shipments,Integer>{

    @Transactional
    @Modifying
    @Query("delete from Shipment s where s.id = :id")
    void deleteShipment(@Param("id") int id);

}