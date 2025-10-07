package com.example.tp1micro.metier;

import com.example.tp1micro.Dao.Idao;

public class MetierImpl implements IMetier {

    private Idao dao;

    public void setDao(Idao dao) {
        this.dao = dao;
    }

    @Override
    public double calcul() {
        return dao.getValue() * 2;
    }
}

