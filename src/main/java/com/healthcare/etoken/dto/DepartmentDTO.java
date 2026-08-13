package com.healthcare.etoken.dto;

import com.healthcare.etoken.model.Department;

public class DepartmentDTO {
    private Long id;
    private String name;
    private String code;
    private String description;
    private String iconClass;
    private boolean active;

    public DepartmentDTO() {}

    public DepartmentDTO(Department dept) {
        this.id = dept.getId();
        this.name = dept.getName();
        this.code = dept.getCode();
        this.description = dept.getDescription();
        this.iconClass = dept.getIconClass();
        this.active = dept.isActive();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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
