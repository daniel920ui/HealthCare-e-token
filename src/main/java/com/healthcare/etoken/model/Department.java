package com.healthcare.etoken.model;

import jakarta.persistence.*;

@Entity
@Table(name = "department")
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 100)
    private String name;

    @Column(nullable = false, length = 10)
    private String code; // e.g. CARD, DERM, PED

    @Column(length = 500)
    private String description;

    @Column(length = 50)
    private String iconClass = "fa-user-md";

    @Column(nullable = false)
    private boolean active = true;

    public Department() {}

    public Department(String name, String code, String description, String iconClass) {
        this.name = name;
        this.code = code;
        this.description = description;
        this.iconClass = iconClass != null ? iconClass : "fa-user-md";
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getIconClass() {
        return iconClass;
    }

    public void setIconClass(String iconClass) {
        this.iconClass = iconClass;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
