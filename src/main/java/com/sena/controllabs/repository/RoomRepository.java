package com.sena.controllabs.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sena.controllabs.entity.RoomEntity;

import java.util.UUID;

@Repository
public interface RoomRepository 
       extends JpaRepository<RoomEntity, UUID> {
}