package com.klef.fsad.exam;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Service {

    @Id
    int id;
    String name;
    String date;
    String status;

    public Service(){}

    public Service(int id,String name,String date,String status){
        this.id=id;
        this.name=name;
        this.date=date;
        this.status=status;
    }
}