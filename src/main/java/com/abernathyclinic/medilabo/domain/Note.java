package com.abernathyclinic.medilabo.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "notes")
public class Note {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long patientId;

    @Column(length = 2000, nullable = false)
    private String comment;

    // ================= GETTERS =================

    public Long getId() {
        return id;
    }

    public Long getPatientId() {
        return patientId;
    }

    public String getComment() {
        return comment;
    }

    // ================= SETTERS =================

    public void setId(Long id) {
        this.id = id;
    }

    public void setPatientId(Long patientId) {
        this.patientId = patientId;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }
}
