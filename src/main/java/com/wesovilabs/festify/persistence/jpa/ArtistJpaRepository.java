package com.wesovilabs.festify.persistence.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wesovilabs.festify.persistence.jpa.entity.ArtistEntity;

public interface ArtistJpaRepository extends JpaRepository<ArtistEntity, Long> {

    
}
