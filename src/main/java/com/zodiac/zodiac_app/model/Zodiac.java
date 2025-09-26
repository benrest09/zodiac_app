package com.zodiac.zodiac_app.model;

import jakarta.persistence.*;

@Entity
@Table(name = "zodiacs")
public class Zodiac {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nama;

    @Column(name = "start_date")
    private String startDate;

    @Column(name = "end_date")
    private String endDate;

    @Column(name = "kabar_baik")
    private String kabarBaik;

    @Column(name = "kabar_buruk")
    private String kabarBuruk;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public String getKabarBaik() {
        return kabarBaik;
    }

    public void setKabarBaik(String kabarBaik) {
        this.kabarBaik = kabarBaik;
    }

    public String getKabarBuruk() {
        return kabarBuruk;
    }

    public void setKabarBuruk(String kabarBuruk) {
        this.kabarBuruk = kabarBuruk;
    }
}
