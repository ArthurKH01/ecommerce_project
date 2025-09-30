package com.example.demo.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.Calendar;
import java.util.Date;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ResetPassword {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long resetPasswordId;

    @Column(nullable = false)
    String otp;

    @Column(nullable = false)
    Date expirationTime;


    @OneToOne
    @JoinColumn(name = "user_id")
    User user;

    @PrePersist
    private void setExpirationTime(){
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.MINUTE, 10);
        this.expirationTime = calendar.getTime();
    }
}
