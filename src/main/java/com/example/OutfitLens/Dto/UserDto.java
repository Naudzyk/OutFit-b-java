package com.example.OutfitLens.Dto;

public record UserDto(
        Long id,
        String name,
        String email,
        String gender,
        Integer age,
        String location,
        String clothingSize
) {}
