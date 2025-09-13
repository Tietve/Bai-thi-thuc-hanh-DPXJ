package org.example.dpxj;

import jakarta.xml.bind.annotation.*;
import java.util.*;

@XmlRootElement(name = "patients")
@XmlAccessorType(XmlAccessType.FIELD)
public class PatientList {
    private List<Patient> patients = new ArrayList<>();

    public List<Patient> getPatients() { return patients; }
    public void setPatients(List<Patient> patients) { this.patients = patients; }
}
