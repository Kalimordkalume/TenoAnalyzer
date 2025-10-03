package integration;

import org.application.usecases.SaveOcupationPerDayUseCase;
import org.domain.entities.DailyRecord;
import org.infrastructure.BinaryDailyRecordRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

public class TestSaveOcupationPerDay {
    
  SaveOcupationPerDayUseCase _saveOcupationPerDayUseCase;
  String fileName = "maxDaily.dat";
  BinaryDailyRecordRepository _binaryDailyRecordRepository;

    @BeforeEach
    public void setup() {
        _binaryDailyRecordRepository = new BinaryDailyRecordRepository();
        _saveOcupationPerDayUseCase = new SaveOcupationPerDayUseCase(_binaryDailyRecordRepository);

        File file = new File("static" + File.separator + fileName);
        if (file.exists()) {
            System.out.println("Eliminando fichero previo: " + file.getAbsolutePath());
            file.delete();
        } else {
            System.out.println("No existe fichero previo, comenzando tests con limpieza.");
        }
    }
    
    @Test
    public void execute() throws IOException, ClassNotFoundException {
        ArrayList<DailyRecord> dailyRecords = arrange();
        Assertions.assertNotNull(dailyRecords);
        Assertions.assertFalse(dailyRecords.isEmpty());



        _saveOcupationPerDayUseCase.execute(dailyRecords);


        ArrayList<DailyRecord> recovered = _binaryDailyRecordRepository.retrieveAll();

        Assertions.assertNotNull(recovered, "La lista recuperada no debe ser null");
        Assertions.assertEquals(dailyRecords.size(), recovered.size(), "El número de elementos debe coincidir");
        Assertions.assertIterableEquals(dailyRecords, recovered, "Los registros guardados y recuperados deben ser iguales");

    }

    private ArrayList<DailyRecord> arrange() {
        LocalDate localDate1 = LocalDate.parse("2025-01-11");
        double maxOcupation1 = 24.5;

        LocalDate localDate2 = LocalDate.parse("2025-04-25");
        double maxOcupation2 = 12;

        LocalDate localDate3 = LocalDate.parse("2025-09-01");
        double maxOcupation3 = 100.56;


        DailyRecord dailyRecord1= new DailyRecord(localDate1, maxOcupation1);
        DailyRecord dailyRecord2 = new DailyRecord(localDate2, maxOcupation2);
        DailyRecord dailyRecord3 = new DailyRecord(localDate3, maxOcupation3);

        ArrayList<DailyRecord> dailyRecords= new ArrayList<>();
        dailyRecords.add(dailyRecord1);
        dailyRecords.add(dailyRecord2);
        dailyRecords.add(dailyRecord3);
        return dailyRecords;
    }


}
