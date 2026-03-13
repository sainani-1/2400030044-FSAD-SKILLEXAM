package com.klef.fsad.exam;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="transport")
public class Transport
{
    @Id
    private int id;
    private String name;
    private String date;
    private String status;
    private String type;

    public Transport()
    {
        
    }

    public Transport(int id,String name,String date,String status,String type)
    {
        this.id=id;
        this.name=name;
        this.date=date;
        this.status=status;
        this.type=type;
    }

    public int getId()
    {
        return id;
    }

    public String getName()
    {
        return name;
    }

    public String getDate()
    {
        return date;
    }

    public String getStatus()
    {
        return status;
    }

    public String getType()
    {
        return type;
    }
}