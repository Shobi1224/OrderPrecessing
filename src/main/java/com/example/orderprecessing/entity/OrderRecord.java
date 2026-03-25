package com.example.orderprecessing.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.Data;

@Entity
@Table(name="order_record")
@Data
public class OrderRecord {

    @Id
    private Long id;

    private String status;

    @Version
    private Long version;
}