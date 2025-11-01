package com.victordev.course_ielts.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Entity
@Table(name = "banners")
@Data
public class Banners {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String imageUrl;

    @Column
    private Date createdAt;

    @Column
    private Date updatedAt;

    @Column
    private String createdBy;

    @Column
    private String updatedBy;


}
