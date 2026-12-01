package com.dptechcodes.erp.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "modules")
public class ErpModule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String moduleName;

    @Column(length = 255)
    private String description;

    // Page this module opens when clicked, e.g. /create-user.html (empty for a group like "Master")
    @Column(length = 255)
    private String url;

    // The module this one sits under (empty for a top-level module like "Master")
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "parent_id")
    private ErpModule parent;

    // Position in the sidebar menu: smaller numbers come first
    private Integer sortOrder = 0;

    @Column(nullable = false)
    private Boolean active = true;

    public ErpModule() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getModuleName() { return moduleName; }
    public void setModuleName(String moduleName) { this.moduleName = moduleName; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }
    public ErpModule getParent() { return parent; }
    public void setParent(ErpModule parent) { this.parent = parent; }
    public Integer getSortOrder() { return sortOrder; }
    public void setSortOrder(Integer sortOrder) { this.sortOrder = sortOrder; }
    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }
}