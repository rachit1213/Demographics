package com.abernathyclinic.medilabo.domain;

import jakarta.persistence.*;

@Entity
public class Note {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long patientId;

    @Column(length = 2000)
    private String comment;

    public Long getId() { return id; }
    public Long getPatientId() { return patientId; }
    public String getComment() { return comment; }

    public void setId(Long id) { this.id = id; }
    public void setPatientId(Long patientId) { this.patientId = patientId; }
    public void setComment(String comment) { this.comment = comment; }
}
