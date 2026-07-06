package it.aulab.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import it.aulab.models.Jeeg;

@Repository("JeegRepositoryImpl")
public class JeegRepositoryImpl implements JeegRepository {
    @Autowired
    private Jeeg jeeg;

    @Override
    public Jeeg getJeeg() {
        return jeeg;
    }

    @Override
    public void setJeeg(Jeeg jeeg) {
        this.jeeg = jeeg;
    }
}
