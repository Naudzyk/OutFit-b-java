package com.example.OutfitLens.Models;


import com.example.OutfitLens.Models.Enum.Gender;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Data
@Table
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String lastName;

    @NotBlank
    @Email
    @Column(nullable = false, unique = true)
    private String email;

    @NotBlank
    @Column(nullable = false)
    private String passwordHash;

    // Пол: MALE, FEMALE, OTHER, PREFER_NOT_TO_SAY
    @Enumerated(EnumType.STRING)
    private Gender gender;

    // Возраст (можно хранить дату рождения, но возраст проще для анализа)
    private Integer age;

    // Страна/город — для локальных трендов
    private String location;

    // Размеры: можно сделать отдельную таблицу, но для MVP — строка
    private String clothingSize; // например: "M", "42", "US 8"

    // Предпочтения по цветам (через запятую или JSON)
    @ElementCollection
    @CollectionTable(name = "user_color_preferences", joinColumns = @JoinColumn(name = "user_id"))
    @Column(name = "color")
    private Set<String> colorPreferences = new HashSet<>();

    // Любимые бренды
    @ElementCollection
    @CollectionTable(name = "user_preferred_brands", joinColumns = @JoinColumn(name = "user_id"))
    @Column(name = "brand")
    private Set<String> preferredBrands = new HashSet<>();

    // Стилевые предпочтения: "casual", "business", "streetwear", "vintage"
    @ElementCollection
    @CollectionTable(name = "user_style_tags", joinColumns = @JoinColumn(name = "user_id"))
    @Column(name = "style_tag")
    private Set<String> styleTags = new HashSet<>();

    // Дата регистрации
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    // Последняя активность
    private LocalDateTime lastActive = LocalDateTime.now();

    // Уникальный реферальный код
    @Column(unique = true)
    private String referralCode;

    // === Вспомогательные методы ===

    public void setPassword(String rawPassword) {
        this.passwordHash = new BCryptPasswordEncoder().encode(rawPassword);
    }

    public boolean verifyPassword(String rawPassword) {
        return new BCryptPasswordEncoder().matches(rawPassword, this.passwordHash);
    }
}
