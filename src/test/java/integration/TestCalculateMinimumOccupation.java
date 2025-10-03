package integration;

import org.application.usecases.CalculateMaximumOcuppationOfCarUseCase;
import org.domain.entities.DailyRecord;

import org.infrastructure.BinaryTenoRecordRepository;
import org.infrastructure.CSVTenoRecordRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.*;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class TestCalculateMinimumOccupation {

    @Test
    public void testMinimumOccupation(){
        CSVTenoRecordRepository _csvRepo = new  CSVTenoRecordRepository("teno-dataset.csv");
        BinaryTenoRecordRepository _binaryRepo = new  BinaryTenoRecordRepository("TenoCars.dat");


        CalculateMaximumOcuppationOfCarUseCase useCase = new CalculateMaximumOcuppationOfCarUseCase(_csvRepo,_binaryRepo);

        ArrayList<DailyRecord> filteredRecords = useCase.execute();

        Assertions.assertNotNull(filteredRecords);
        //22/11 = 2
        //24/9 = 2,66
        // 27 / 6= 4,5
        // 26 / 7 = 3,71
        // 83 / 8 = 10,375
        // 83 / 8 = 10,375
        // 77 / 7 = 11
        // 69 /4 = 17,25
        // 63 / 6 = 10,5
        // 52 / 2 = 26 -> Este es el máximo
        // 3/ 1 = 3
        DailyRecord dailyRecordFromFiltered = filteredRecords.getFirst();
        DailyRecord manualPicked = new DailyRecord(LocalDateTime.parse("2025-01-01T18:00:00").toLocalDate(), 26);

        Assertions.assertEquals(manualPicked,dailyRecordFromFiltered);

        for (DailyRecord filteredRecord : filteredRecords) {
            System.out.println(filteredRecord.toString());
        }


    }


    private String buildPath() {
        return "static" + File.separator + "TenoCars.dat";

    }

}
