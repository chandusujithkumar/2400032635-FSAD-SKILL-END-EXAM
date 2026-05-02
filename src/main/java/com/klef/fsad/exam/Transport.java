package com.klef.fsad.exam;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "transport")

public class Transport 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    @Temporal(TemporalType.DATE)
    private Date date;

    private String status;

    private String type;

    // Default constructor
    public Transport() {}

    // Parameterized constructor
    public Transport(int id, String name, Date date, String status, String type) {
        this.id = id;
        this.name = name;
        this.date = date;
        this.status = status;
        this.type = type;
    }

    // toString (important for output)
    public String toString() {
        return id + " " + name + " " + status + " " + type;
    }
}