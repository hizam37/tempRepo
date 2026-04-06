package org.writer;

import org.junit.jupiter.api.Test;
import org.writer.model.CsvWriter;
import org.writer.model.Person;

import java.io.File;
import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CsvWriterTest {

    /**
     * Here we are testing if the objects are printed successfully
     * inside csv file
     * */
    @Test
    void whenTypeOfFileCorrectWriteToCsvTest() throws IOException {
        Person annotatedPerson = new Person();
        CsvWriter csvWriter = new CsvWriter();
        csvWriter.writeToCsv(List.of(annotatedPerson), "Persons.csv");
        File file = new File("Persons.csv");
        assertTrue(file.exists());
    }


    /**
     * Here we are testing if the objects are not successfully printed
     * inside csv file if file type is wrong
     * */
    @Test
    void throwWhenTypeOfFileIsInCorrectWriteToCsvTest(){
        Person annotatedPerson = new Person();
        CsvWriter csvWriter = new CsvWriter();
        List<Person> annotatedPersonList = List.of(annotatedPerson);
        assertThrows(IllegalArgumentException.class, () ->  csvWriter.writeToCsv(annotatedPersonList, "Persons.txt"));
    }

}
