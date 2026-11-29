package com.Rakesh.Testing.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity 
@Table(name = "data")
public class DataModel {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false, length = 255)
    private String name;

    @Column(columnDefinition = "INTEGER")
    private int age;


    public DataModel(){

    }
    public DataModel(String name ,int age){
        this.name = name;
        this.age = age;
    }
    public void setName(String name){
        this.name = name ;
    }
    public String getName(){
        return name;
    }
    public void setAge(int age ){
        this.age = age;
    }
    public int getAge(){
        return age;
    }
    public void setId(int id ){
        this.id = id;
    }
    public int getId(){
        return id;
    }


}
