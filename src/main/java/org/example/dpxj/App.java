package org.example.dpxj;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.databind.SerializationFeature;
import jakarta.xml.bind.*;

import java.io.File;
import java.time.LocalDate;
import java.util.*;

public class App {

    // 1) inputData(): Creates a list of objects
    public static List<Patient> inputData() {
        List<Patient> list = new ArrayList<>();
        list.add(new Patient(1, "Larry Ellison", 70, 1.75f, 'A', true, LocalDate.of(1998,12,25)));
        list.add(new Patient(2, "Jane Doe", 55, 1.65f, 'O', false, LocalDate.of(2000,5,20)));
        list.add(new Patient(3, "Bob Stone", 80, 1.80f, 'B', true, LocalDate.of(1995,1,15)));
        return list;
    }

    // 2) writeDataToFileXML(): Export the list to a file with format: *.xml
    public static void writeDataToFileXML(List<Patient> patients, String filename) throws Exception {
        PatientList wrapper = new PatientList();
        wrapper.setPatients(patients);

        JAXBContext context = JAXBContext.newInstance(PatientList.class);
        Marshaller marshaller = context.createMarshaller();
        marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
        marshaller.marshal(wrapper, new File(filename));
    }

    // 3) writeDataToFileJSON(): Export the list to a file with format: *.json
    public static void writeDataToFileJSON(List<Patient> patients, String filename) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        mapper.writerWithDefaultPrettyPrinter().writeValue(new File(filename), patients);
    }

    // 4) readDataFromFileXML(): Imports data from an xml file to the list, and output to console.
    public static void readDataFromFileXML(String filename) throws Exception {
        JAXBContext context = JAXBContext.newInstance(PatientList.class);
        Unmarshaller unmarshaller = context.createUnmarshaller();
        PatientList wrapper = (PatientList) unmarshaller.unmarshal(new File(filename));
        wrapper.getPatients().forEach(System.out::println);
    }

    // 5) readDataFromFileJSON(): Imports data from a json file to the list, and output to console.
    public static void readDataFromFileJSON(String filename) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        Patient[] arr = mapper.readValue(new File(filename), Patient[].class);
        Arrays.asList(arr).forEach(System.out::println);
    }

    public static void main(String[] args) throws Exception {
        List<Patient> patients = inputData();

        writeDataToFileXML(patients, "patients.xml");
        writeDataToFileJSON(patients, "patients.json");

        System.out.println("== XML Data ==");
        readDataFromFileXML("patients.xml");

        System.out.println("== JSON Data ==");
        readDataFromFileJSON("patients.json");
    }
}
