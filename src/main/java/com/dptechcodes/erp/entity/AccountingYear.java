package com.dptechcodes.erp.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "accounting_years")
public class AccountingYear {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String yearLabel;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;

    @Column(nullable = false)
    private Boolean active = true;

    public AccountingYear() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getYearLabel() { return yearLabel; }
    public void setYearLabel(String yearLabel) { this.yearLabel = yearLabel; }
    public Company getCompany() { return company; }
    public void setCompany(Company company) { this.company = company; }
    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }
}