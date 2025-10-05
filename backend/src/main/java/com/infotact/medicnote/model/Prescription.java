package com.infotact.medicnote.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.Date;

@Document(collection = "prescriptions")
public class Prescription {
    @Id
    private String id;
    private String doctorId;
    private String patientId;
    private String content;
    private Date createdAt = new Date();

    // getters and setters
    public String getId(){return id;}
    public void setId(String id){this.id = id;}
    public String getDoctorId(){return doctorId;}
    public void setDoctorId(String doctorId){this.doctorId = doctorId;}
    public String getPatientId(){return patientId;}
    public void setPatientId(String patientId){this.patientId = patientId;}
    public String getContent(){return content;}
    public void setContent(String content){this.content = content;}
    public Date getCreatedAt(){return createdAt;}
    public void setCreatedAt(Date createdAt){this.createdAt = createdAt;}
}
