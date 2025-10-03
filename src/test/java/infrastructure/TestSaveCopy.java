package infrastructure;

import org.domain.entities.TenoRecord;
import org.infrastructure.BinaryTenoRecordRepository;
import org.infrastructure.CSVTenoRecordRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.*;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class TestSaveCopy {
    private final String fileName = "TenoCars.dat";


    @Test
    public void testSaveCopy() {
        ArrayList<TenoRecord> content = getContent();

        BinaryTenoRecordRepository _repo = new BinaryTenoRecordRepository(fileName);
        _repo.saveRecords(content,fileName);

        boolean result = findBinaryAfterCreation();

        Assertions.assertTrue(result);
        Assertions.assertTrue(ensureBinaryHasExpectedCapacity());
        // Datos cogidos a mano : 2025-09-28T15:00:00,5,161 registro número 2944 fecha,vehiculos,personas
        // Datos cogidos a mano : 2025-01-16T10:00:00,17,34 registro número 153 fecha,vehiculos,personas
        TenoRecord manualRecord1 = new TenoRecord(LocalDateTime.parse("2025-09-28T15:00:00").toLocalDate(),161,5);
        TenoRecord manualRecord2 = new TenoRecord(LocalDateTime.parse("2025-01-16T10:00:00").toLocalDate(),34,17);

        ArrayList<TenoRecord> contentFromBinary = _repo.retrieveAll();

        Assertions.assertTrue(contentFromBinary.contains(manualRecord1));
        Assertions.assertTrue(contentFromBinary.contains(manualRecord2));
    }

    private ArrayList<TenoRecord> getContent() {
        CSVTenoRecordRepository _repo = new CSVTenoRecordRepository("teno-dataset.csv");
        try {
            return _repo.retrieveAll();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    private String buildPath() {
        return "static" + File.separator + "TenoCars.dat";

    }

    private boolean findBinaryAfterCreation(){

        File source = new File(buildPath());

        if (source.exists() && source.canRead() && source.canWrite() && source.isFile()){
            return true;}
        else {
            return false;
        }

    }

    private boolean ensureBinaryHasExpectedCapacity(){
        try {
            FileInputStream fis = new FileInputStream(buildPath());
            ObjectInputStream ois = new ObjectInputStream(fis);
            return ois.readInt() == 2960;
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }

}
