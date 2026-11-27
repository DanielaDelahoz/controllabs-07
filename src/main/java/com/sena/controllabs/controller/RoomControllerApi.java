package com.sena.controllabs.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.sena.controllabs.dto.RoomCreateRequest;
import com.sena.controllabs.dto.RoomResponse;

import jakarta.validation.Valid;

@RequestMapping("/rooms")
public interface RoomControllerApi {

    @GetMapping
    ResponseEntity<List<RoomResponse>> getAllRooms();

    @GetMapping("/{id}")
    ResponseEntity<RoomResponse> getRoomById(@PathVariable UUID id);

    @PostMapping
    ResponseEntity<RoomResponse> createRoom(
            @Valid @RequestBody RoomCreateRequest request);

    @DeleteMapping("/{id}")
    ResponseEntity<Void> deleteRoom(@PathVariable UUID id);
}