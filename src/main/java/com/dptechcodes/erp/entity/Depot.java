package com.dptechcodes.erp.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "depots")
public class Depot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String depotName;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;

    @Column(nullable = false)
    private Boolean active = true;

    public Depot() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getDepotName() { return depotName; }
    public void setDepotName(String depotName) { this.depotName = depotName; }
    public Company getCompany() { return company; }
    public void setCompany(Company company) { this.company = company; }
    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }
}