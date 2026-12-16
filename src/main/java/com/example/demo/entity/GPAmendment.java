package com.example.demo.entity;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "gp_amendment")
public class GPAmendment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "gp_user_id", nullable = false)
    private GPUser gpUser;

    @Column(name = "staff_id", nullable = false, length = 50)
    private String staffId;

    @Column(name = "changed_at")
    private LocalDateTime changedAt;

    @Column(name = "change_note", nullable = false, columnDefinition = "TEXT")
    private String changeNote;

    public GPAmendment() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public GPUser getGpUser() {
        return gpUser;
    }

    public void setGpUser(GPUser gpUser) {
        this.gpUser = gpUser;
    }

    public String getStaffId() {
        return staffId;
    }

    public void setStaffId(String staffId) {
        this.staffId = staffId;
    }

    public LocalDateTime getChangedAt() {
        return changedAt;
    }

    public void setChangedAt(LocalDateTime changedAt) {
        this.changedAt = changedAt;
    }

    public String getChangeNote() {
        return changeNote;
    }

    public void setChangeNote(String changeNote) {
        this.changeNote = changeNote;
    }
}