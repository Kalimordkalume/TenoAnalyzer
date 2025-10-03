package infrastructure;

import org.domain.entities.TenoRecord;
import org.infrastructure.CSVTenoRecordRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.ArrayList;

public class TestExtractContentFromCsv {

    @Test
    public void readFile(){
        CSVTenoRecordRepository _repo = new CSVTenoRecordRepository("teno-dataset.csv");

        try {
            ArrayList<TenoRecord> content = _repo.retrieveAll();
            Assertions.assertEquals(2960,content.size());

        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }

}
