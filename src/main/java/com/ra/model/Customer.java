package com.ra.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.commons.lang3.EnumUtils;

import javax.management.relation.Role;
import javax.persistence.*;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@Table(name = "customer")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id",unique = true)
    private int id;
    @Column(name = "customerName",nullable = false)
    private  String customerName;
    @Column(name = "email",unique = true,nullable = false)
    private  String email;
    @Column(name = "password",nullable = false)
    private  String password;
    @Column(name = "phone", nullable = false)
    private  String phone;
    @Column(name = "role")
    @Enumerated(EnumType.STRING)
    private Role role;
}
