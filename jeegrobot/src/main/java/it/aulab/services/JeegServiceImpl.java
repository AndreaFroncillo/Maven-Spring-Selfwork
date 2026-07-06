package it.aulab.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import it.aulab.Side;
import it.aulab.models.Arm;
import it.aulab.models.Jeeg;
import it.aulab.models.Leg;
import it.aulab.repository.JeegRepository;

@Component("JeegService")
public class JeegServiceImpl implements JeegService {

    @Autowired
    private JeegRepository repository;

    public JeegRepository getRepository() {
        return repository;
    }

    @Override
    public void attack() {
        if(repository.getJeeg() != null) {
            Jeeg jeeg = this.repository.getJeeg();
            Arm armSx = jeeg.getArmSx();
            Arm armDx = jeeg.getArmDx();
            armSx.attack(Side.SX);
            armDx.attack(Side.DX);
        } 
    }

    @Override
    public void move() {
       if(repository.getJeeg() != null) {
            Jeeg jeeg = this.repository.getJeeg();
            Leg leg = jeeg.getLeg();
            leg.walkForward();
            leg.walkBackward();
        } 
    }


}
