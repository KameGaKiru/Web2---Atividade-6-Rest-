package com.pao.kentin.model.entities;

import java.sql.Timestamp;

public class Fornada {
    private int id;
    private int paoId;
    private Timestamp dataHoraInicio;

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public int getPaoId() {
        return paoId;
    }
    public void setPaoId(int paoId) {
        this.paoId = paoId;
    }

    public Timestamp getDataHoraInicio() {
        return dataHoraInicio;
    }
    public void setDataHoraInicio(Timestamp dataHoraInicio) {
        this.dataHoraInicio = dataHoraInicio;
    }
}
