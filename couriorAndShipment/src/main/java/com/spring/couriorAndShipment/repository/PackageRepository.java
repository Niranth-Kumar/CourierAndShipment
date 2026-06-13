package com.spring.couriorAndShipment.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring.couriorAndShipment.entity.PackageEntity;

public interface PackageRepository extends JpaRepository<PackageEntity, Integer> {

}
